package View;

import javax.swing.*;
import java.awt.*;
import Model.GameBoard;

public class BoardPanel extends JPanel {
    private JButton[][] buttons;
    private GameBoard board;
    
    public BoardPanel(GameBoard board) {
        this.board = board;
        this.buttons = new JButton[GameBoard.BOARD_SIZE][GameBoard.BOARD_SIZE];
        initializePanel();
    }
    
    private void initializePanel() {
        setLayout(new GridLayout(GameBoard.BOARD_SIZE, GameBoard.BOARD_SIZE, 1, 1));
        setBackground(new Color(240, 240, 245));
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 180, 200), 2),
            BorderFactory.createEmptyBorder(2, 2, 2, 2)
        ));
        
        int fontSize = 16;
        Font buttonFont = new Font("Segoe UI", Font.BOLD, fontSize);
        
        for (int i = 0; i < GameBoard.BOARD_SIZE; i++) {
            for (int j = 0; j < GameBoard.BOARD_SIZE; j++) {
                JButton button = new JButton();
                button.setFont(buttonFont);
                button.setFocusPainted(false);
                button.setBackground(new Color(255, 255, 255));
                button.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(220, 220, 230), 1),
                    BorderFactory.createEmptyBorder(5, 5, 5, 5)
                ));
                button.setOpaque(true);
                button.setCursor(new Cursor(Cursor.HAND_CURSOR));
                
                button.addMouseListener(new java.awt.event.MouseAdapter() {
                    public void mouseEntered(java.awt.event.MouseEvent evt) {
                        JButton btn = (JButton) evt.getSource();
                        if (btn.getText().isEmpty()) {
                            btn.setBackground(new Color(245, 245, 255));
                            btn.setBorder(BorderFactory.createCompoundBorder(
                                BorderFactory.createLineBorder(new Color(180, 180, 220), 1),
                                BorderFactory.createEmptyBorder(5, 5, 5, 5)
                            ));
                        }
                    }
                    public void mouseExited(java.awt.event.MouseEvent evt) {
                        JButton btn = (JButton) evt.getSource();
                        if (btn.getText().isEmpty()) {
                            btn.setBackground(new Color(255, 255, 255));
                            btn.setBorder(BorderFactory.createCompoundBorder(
                                BorderFactory.createLineBorder(new Color(220, 220, 230), 1),
                                BorderFactory.createEmptyBorder(5, 5, 5, 5)
                            ));
                        }
                    }
                });
                
                buttons[i][j] = button;
                add(button);
            }
        }
    }
    
    public JButton getButton(int row, int col) {
        return buttons[row][col];
    }
    
    public void updateButton(int row, int col, char player) {
        JButton button = buttons[row][col];
        button.setText(String.valueOf(player));
        
        if (player == GameBoard.HUMAN) {
            button.setForeground(new Color(220, 20, 60));
            button.setBackground(new Color(255, 240, 240));
            button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 180, 180), 2),
                BorderFactory.createEmptyBorder(4, 4, 4, 4)
            ));
        } else if (player == GameBoard.AI) {
            button.setForeground(new Color(70, 130, 180));
            button.setBackground(new Color(240, 245, 255));
            button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 200, 220), 2),
                BorderFactory.createEmptyBorder(4, 4, 4, 4)
            ));
        }
        
        for (java.awt.event.MouseListener listener : button.getMouseListeners()) {
            button.removeMouseListener(listener);
        }
        button.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
    }
    
    public void resetBoard() {
        for (int i = 0; i < GameBoard.BOARD_SIZE; i++) {
            for (int j = 0; j < GameBoard.BOARD_SIZE; j++) {
                JButton button = buttons[i][j];
                button.setText("");
                button.setBackground(new Color(255, 255, 255));
                button.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(220, 220, 230), 1),
                    BorderFactory.createEmptyBorder(5, 5, 5, 5)
                ));
                button.setEnabled(true);
                button.setCursor(new Cursor(Cursor.HAND_CURSOR));
                
                final JButton btn = button;
                button.addMouseListener(new java.awt.event.MouseAdapter() {
                    public void mouseEntered(java.awt.event.MouseEvent evt) {
                        if (btn.getText().isEmpty()) {
                            btn.setBackground(new Color(245, 245, 255));
                            btn.setBorder(BorderFactory.createCompoundBorder(
                                BorderFactory.createLineBorder(new Color(180, 180, 220), 1),
                                BorderFactory.createEmptyBorder(5, 5, 5, 5)
                            ));
                        }
                    }
                    public void mouseExited(java.awt.event.MouseEvent evt) {
                        if (btn.getText().isEmpty()) {
                            btn.setBackground(new Color(255, 255, 255));
                            btn.setBorder(BorderFactory.createCompoundBorder(
                                BorderFactory.createLineBorder(new Color(220, 220, 230), 1),
                                BorderFactory.createEmptyBorder(5, 5, 5, 5)
                            ));
                        }
                    }
                });
            }
        }
    }
    
    public void disableAllButtons() {
        for (int i = 0; i < GameBoard.BOARD_SIZE; i++) {
            for (int j = 0; j < GameBoard.BOARD_SIZE; j++) {
                buttons[i][j].setEnabled(false);
                buttons[i][j].setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
            }
        }
    }
    
    public void highlightWinningCells(java.util.List<java.awt.Point> winningLine, char player) {
        Color winColor;
        if (player == GameBoard.HUMAN) {
            winColor = new Color(255, 200, 200);
        } else {
            winColor = new Color(200, 220, 255);
        }
        
        for (java.awt.Point p : winningLine) {
            buttons[p.x][p.y].setBackground(winColor);
            buttons[p.x][p.y].setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(player == GameBoard.HUMAN ? 
                    new Color(220, 20, 60) : new Color(70, 130, 180), 3),
                BorderFactory.createEmptyBorder(3, 3, 3, 3)
            ));
        }
    }
}