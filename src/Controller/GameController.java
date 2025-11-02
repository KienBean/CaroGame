package Controller;

import Model.GameBoard;
import View.GameFrame;
import View.BoardPanel;
import Algorithm.MinimaxAI;
import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

public class GameController {
    private GameBoard board;
    private GameFrame frame;
    private MinimaxAI ai;
    private boolean gameOver;
    private boolean humanTurn;
    private int humanWins;
    private int aiWins;
    private int draws;
    private int difficulty;
    
    public GameController() {
        this.board = new GameBoard();
        this.ai = new MinimaxAI(board);
        this.difficulty = 2;
        this.frame = new GameFrame(this);
        initializeGame();
        setupEventListeners();
    }
    
    private void initializeGame() {
        gameOver = false;
        
        // Lấy chế độ chơi từ radio buttons
        if (frame.getUserFirstButton().isSelected()) {
            humanTurn = true;
        } else {
            humanTurn = false;
        }
        
        // Cài đặt độ khó
        setAIDifficulty(difficulty);
        
        frame.setVisible(true);
        updateStatus();
        
        // Nếu máy đi trước, cho máy đi ngay
        if (!humanTurn) {
            startAIFirstMove();
        }
    }
    
    private void setAIDifficulty(int level) {
        switch (level) {
            case 1: // Dễ
                ai.setMaxDepth(2);
                break;
            case 2: // Trung bình
                ai.setMaxDepth(3);
                break;
            case 3: // Khó
                ai.setMaxDepth(4);
                break;
        }
        this.difficulty = level;
    }
    
    private void setupEventListeners() {
        BoardPanel boardPanel = frame.getBoardPanel();
        for (int i = 0; i < GameBoard.BOARD_SIZE; i++) {
            for (int j = 0; j < GameBoard.BOARD_SIZE; j++) {
                final int row = i;
                final int col = j;
                boardPanel.getButton(i, j).addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        if (!gameOver && humanTurn && board.isValidMove(row, col)) {
                            makeHumanMove(row, col);
                        }
                    }
                });
            }
        }
        
        frame.getNewGameButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                startNewGame();
            }
        });
        
        frame.getExitButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int result = JOptionPane.showConfirmDialog(frame, 
                    "Bạn có chắc muốn thoát game?", "Thoát Game", 
                    JOptionPane.YES_NO_OPTION);
                if (result == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });
        
        // Sự kiện khi thay đổi chế độ chơi
        frame.getUserFirstButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!gameOver) {
                    int result = JOptionPane.showConfirmDialog(frame, 
                        "Thay đổi chế độ chơi sẽ bắt đầu game mới. Bạn có muốn tiếp tục?", 
                        "Thay đổi chế độ", JOptionPane.YES_NO_OPTION);
                    if (result == JOptionPane.YES_OPTION) {
                        startNewGame();
                    } else {
                        // Reset về trạng thái cũ
                        frame.getUserFirstButton().setSelected(!frame.getUserFirstButton().isSelected());
                        frame.getAiFirstButton().setSelected(!frame.getAiFirstButton().isSelected());
                    }
                }
            }
        });
        
        frame.getAiFirstButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!gameOver) {
                    int result = JOptionPane.showConfirmDialog(frame, 
                        "Thay đổi chế độ chơi sẽ bắt đầu game mới. Bạn có muốn tiếp tục?", 
                        "Thay đổi chế độ", JOptionPane.YES_NO_OPTION);
                    if (result == JOptionPane.YES_OPTION) {
                        startNewGame();
                    } else {
                        // Reset về trạng thái cũ
                        frame.getUserFirstButton().setSelected(!frame.getUserFirstButton().isSelected());
                        frame.getAiFirstButton().setSelected(!frame.getAiFirstButton().isSelected());
                    }
                }
            }
        });
    }
    
    private void startNewGame() {
        board.resetBoard();
        frame.getBoardPanel().resetBoard();
        gameOver = false;
        
        // Lấy chế độ chơi từ radio buttons
        if (frame.getUserFirstButton().isSelected()) {
            humanTurn = true;
            frame.resetGameUI(true);
        } else {
            humanTurn = false;
            frame.resetGameUI(false);
            startAIFirstMove();
        }
        updateStatus();
    }
    
    private void startAIFirstMove() {
        Timer timer = new Timer(800, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                makeAIMove();
                humanTurn = true;
                updateStatus();
            }
        });
        timer.setRepeats(false);
        timer.start();
    }
    
    private void updateStatus() {
        boolean isUserFirst = frame.getUserFirstButton().isSelected();
        frame.updateGameStatus(humanTurn, isUserFirst);
        
        // Cập nhật độ khó từ combobox
        int selectedDifficulty = frame.getDifficultyComboBox().getSelectedIndex() + 1;
        if (selectedDifficulty != difficulty) {
            setAIDifficulty(selectedDifficulty);
        }
    }
    
    private void makeHumanMove(int row, int col) {
        makeMove(row, col, GameBoard.HUMAN);
        humanTurn = false;
        updateStatus();
        
        if (!gameOver) {
            Timer timer = new Timer(600, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    makeAIMove();
                    humanTurn = true;
                    updateStatus();
                }
            });
            timer.setRepeats(false);
            timer.start();
        }
    }
    
    private void makeAIMove() {
        frame.getStatusLabel().setText("<html><div style='text-align: center;'>"
                + "<b style='color: #2C3E50;'>" + (frame.getUserFirstButton().isSelected() ? "Người đi trước" : "Máy đi trước") + "</b><br>"
                + "<span style='color: #3498DB; font-size: 14px;'>Máy đang suy nghĩ... 🤖</span>"
                + "</div></html>");
        
        Timer timer = new Timer(300, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int[] bestMove = ai.findBestMove();
                makeMove(bestMove[0], bestMove[1], GameBoard.AI);
                humanTurn = true;
                updateStatus();
            }
        });
        timer.setRepeats(false);
        timer.start();
    }
    
    private void makeMove(int row, int col, char player) {
        board.setCell(row, col, player);
        frame.getBoardPanel().updateButton(row, col, player);
        
        if (board.checkWin(row, col, player)) {
            gameOver = true;
            List<Point> winningLine = findWinningLine(row, col, player);
            frame.getBoardPanel().highlightWinningCells(winningLine, player);
            
            String winner = (player == GameBoard.HUMAN) ? "Người chơi (X)" : "Máy (O)";
            frame.showGameOver(winner + " THẮNG!", player == GameBoard.HUMAN);
            
            JOptionPane.showMessageDialog(frame, 
                "<html><div style='text-align: center;'><b style='font-size: 16px;'>" + winner + " THẮNG!</b><br>"
                + "Chúc mừng chiến thắng!</div></html>", 
                "Kết thúc game", 
                JOptionPane.INFORMATION_MESSAGE);
            
            if (player == GameBoard.HUMAN) {
                humanWins++;
            } else {
                aiWins++;
            }
            updateScores();
            frame.getBoardPanel().disableAllButtons();
            updateStatus();
        } else if (board.isBoardFull()) {
            gameOver = true;
            frame.showGameOver("HÒA!", false);
            JOptionPane.showMessageDialog(frame, 
                "<html><div style='text-align: center;'><b style='font-size: 16px;'>HÒA!</b><br>"
                + "Hai bên ngang tài ngang sức!</div></html>", 
                "Kết thúc game", 
                JOptionPane.INFORMATION_MESSAGE);
            draws++;
            updateScores();
            updateStatus();
        }
    }
    
    private List<Point> findWinningLine(int row, int col, char player) {
        List<Point> winningLine = new ArrayList<>();
        int[] dx = {1, 0, 1, 1};
        int[] dy = {0, 1, 1, -1};

        for (int dir = 0; dir < 4; dir++) {
            winningLine.clear();
            int count = 1;
            winningLine.add(new Point(row, col));

            int r = row + dx[dir];
            int c = col + dy[dir];
            while (r >= 0 && r < GameBoard.BOARD_SIZE && c >= 0 && c < GameBoard.BOARD_SIZE && 
                   board.getCell(r, c) == player) {
                winningLine.add(new Point(r, c));
                count++;
                r += dx[dir];
                c += dy[dir];
            }

            r = row - dx[dir];
            c = col - dy[dir];
            while (r >= 0 && r < GameBoard.BOARD_SIZE && c >= 0 && c < GameBoard.BOARD_SIZE && 
                   board.getCell(r, c) == player) {
                winningLine.add(new Point(r, c));
                count++;
                r -= dx[dir];
                c -= dy[dir];
            }

            if (count >= GameBoard.WIN_COUNT) {
                return winningLine;
            }
            winningLine.clear();
        }
        return winningLine;
    }
    
    private void updateScores() {
        frame.updateScores(humanWins, aiWins);
        frame.updateStats(humanWins, aiWins, draws);
    }
    
    public GameBoard getGameBoard() {
        return board;
    }
}