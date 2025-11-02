package Algorithm;

import Model.GameBoard;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MinimaxAI {
    private GameBoard board;
    private Random random;
    private int nodesEvaluated;
    private int maxDepth;
    
    public MinimaxAI(GameBoard board) {
        this.board = board;
        this.random = new Random();
        this.nodesEvaluated = 0;
        this.maxDepth = 3; // Giảm độ sâu để tăng tốc độ
    }
    
    public int[] findBestMove() {
        nodesEvaluated = 0;
        
        // Ưu tiên tấn công và phòng thủ trước khi dùng minimax
        int[] urgentMove = findUrgentMove();
        if (urgentMove != null) {
            return urgentMove;
        }
        
        int bestScore = Integer.MIN_VALUE;
        List<int[]> bestMoves = new ArrayList<>();
        
        // Chỉ xét các nước đi có triển vọng
        List<int[]> candidateMoves = getCandidateMoves();
        
        for (int[] move : candidateMoves) {
            int i = move[0], j = move[1];
            if (board.getCell(i, j) == GameBoard.EMPTY) {
                board.setCell(i, j, GameBoard.AI);
                int score = minimaxWithAlphaBeta(maxDepth - 1, Integer.MIN_VALUE, Integer.MAX_VALUE, false);
                board.setCell(i, j, GameBoard.EMPTY);
                
                if (score > bestScore) {
                    bestScore = score;
                    bestMoves.clear();
                    bestMoves.add(new int[]{i, j});
                } else if (score == bestScore) {
                    bestMoves.add(new int[]{i, j});
                }
            }
        }
        
        // Nếu không tìm thấy nước đi tốt, chọn ngẫu nhiên từ candidate moves
        if (bestMoves.isEmpty() && !candidateMoves.isEmpty()) {
            return candidateMoves.get(random.nextInt(candidateMoves.size()));
        }
        
        return bestMoves.get(random.nextInt(bestMoves.size()));
    }

    /**
     * Tìm nước đi cấp bách (tấn công hoặc phòng thủ)
     */
    private int[] findUrgentMove() {
        // Ưu tiên tấn công: tìm chuỗi 4 quân của AI
        int[] winningMove = findWinningMove(GameBoard.AI);
        if (winningMove != null) return winningMove;
        
        // Ưu tiên phòng thủ: chặn chuỗi 4 quân của người chơi
        int[] blockingMove = findWinningMove(GameBoard.HUMAN);
        if (blockingMove != null) return blockingMove;
        
        // Ưu tiên tấn công: tìm chuỗi 3 quân của AI
        int[] attackMove = findThreatMove(GameBoard.AI, 3);
        if (attackMove != null) return attackMove;
        
        // Ưu tiên phòng thủ: chặn chuỗi 3 quân của người chơi
        int[] defenseMove = findThreatMove(GameBoard.HUMAN, 3);
        if (defenseMove != null) return defenseMove;
        
        return null;
    }

    /**
     * Tìm nước đi để hoàn thành chuỗi 5 quân
     */
    private int[] findWinningMove(char player) {
        for (int i = 0; i < GameBoard.BOARD_SIZE; i++) {
            for (int j = 0; j < GameBoard.BOARD_SIZE; j++) {
                if (board.getCell(i, j) == GameBoard.EMPTY) {
                    // Thử đặt quân và kiểm tra xem có thắng không
                    board.setCell(i, j, player);
                    boolean wins = board.checkWin(i, j, player);
                    board.setCell(i, j, GameBoard.EMPTY);
                    if (wins) {
                        return new int[]{i, j};
                    }
                }
            }
        }
        return null;
    }

    /**
     * Tìm nước đi để tạo ra hoặc chặn đe dọa
     */
    private int[] findThreatMove(char player, int threatLength) {
        for (int i = 0; i < GameBoard.BOARD_SIZE; i++) {
            for (int j = 0; j < GameBoard.BOARD_SIZE; j++) {
                if (board.getCell(i, j) == GameBoard.EMPTY) {
                    board.setCell(i, j, player);
                    
                    // Kiểm tra xem có tạo ra đe dọa không
                    boolean hasThreat = checkThreat(player, threatLength);
                    
                    board.setCell(i, j, GameBoard.EMPTY);
                    
                    if (hasThreat) {
                        return new int[]{i, j};
                    }
                }
            }
        }
        return null;
    }

    /**
     * Kiểm tra xem có đe dọa (chuỗi gần hoàn chỉnh) không
     */
    private boolean checkThreat(char player, int threatLength) {
        int[] dx = {1, 0, 1, 1};
        int[] dy = {0, 1, 1, -1};

        for (int i = 0; i < GameBoard.BOARD_SIZE; i++) {
            for (int j = 0; j < GameBoard.BOARD_SIZE; j++) {
                if (board.getCell(i, j) == player) {
                    for (int dir = 0; dir < 4; dir++) {
                        int count = countConsecutive(i, j, dx[dir], dy[dir], player);
                        if (count >= threatLength) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /**
     * Đếm số quân liên tiếp theo hướng
     */
    private int countConsecutive(int row, int col, int dx, int dy, char player) {
        int count = 1;
        
        // Đếm theo hướng đi
        int r = row + dx;
        int c = col + dy;
        while (r >= 0 && r < GameBoard.BOARD_SIZE && c >= 0 && c < GameBoard.BOARD_SIZE && 
               board.getCell(r, c) == player) {
            count++;
            r += dx;
            c += dy;
        }

        // Đếm theo hướng ngược lại
        r = row - dx;
        c = col - dy;
        while (r >= 0 && r < GameBoard.BOARD_SIZE && c >= 0 && c < GameBoard.BOARD_SIZE && 
               board.getCell(r, c) == player) {
            count++;
            r -= dx;
            c -= dy;
        }

        return count;
    }

    /**
     * Lấy danh sách nước đi tiềm năng (giới hạn số lượng)
     */
    private List<int[]> getCandidateMoves() {
        List<int[]> moves = new ArrayList<>();
        List<int[]> highPriority = new ArrayList<>();
        List<int[]> mediumPriority = new ArrayList<>();
        List<int[]> lowPriority = new ArrayList<>();
        
        // Giới hạn số lượng nước đi cần xét
        int maxMoves = 20;
        
        for (int i = 0; i < GameBoard.BOARD_SIZE; i++) {
            for (int j = 0; j < GameBoard.BOARD_SIZE; j++) {
                if (board.getCell(i, j) == GameBoard.EMPTY && hasNeighbor(i, j, 2)) {
                    int priority = calculateMovePriority(i, j);
                    int[] move = new int[]{i, j};
                    
                    if (priority >= 80) {
                        highPriority.add(move);
                    } else if (priority >= 50) {
                        mediumPriority.add(move);
                    } else if (priority >= 20) {
                        lowPriority.add(move);
                    }
                }
            }
        }
        
        // Ưu tiên các nước đi có điểm cao
        moves.addAll(highPriority);
        
        // Thêm các nước đi trung bình nếu cần
        if (moves.size() < maxMoves / 2) {
            moves.addAll(mediumPriority);
        }
        
        // Thêm các nước đi thấp nếu vẫn còn slot
        if (moves.size() < maxMoves) {
            moves.addAll(lowPriority);
        }
        
        // Nếu vẫn không đủ, thêm một số nước đi ngẫu nhiên
        if (moves.isEmpty()) {
            for (int i = 0; i < GameBoard.BOARD_SIZE && moves.size() < maxMoves; i++) {
                for (int j = 0; j < GameBoard.BOARD_SIZE && moves.size() < maxMoves; j++) {
                    if (board.getCell(i, j) == GameBoard.EMPTY) {
                        moves.add(new int[]{i, j});
                    }
                }
            }
        }
        
        // Giới hạn số lượng nước đi tối đa
        if (moves.size() > maxMoves) {
            return moves.subList(0, maxMoves);
        }
        
        return moves;
    }

    /**
     * Tính độ ưu tiên cho nước đi
     */
    private int calculateMovePriority(int row, int col) {
        int priority = 0;
        
        // Ưu tiên vị trí trung tâm
        int centerRow = GameBoard.BOARD_SIZE / 2;
        int centerCol = GameBoard.BOARD_SIZE / 2;
        int distanceFromCenter = Math.abs(row - centerRow) + Math.abs(col - centerCol);
        priority += (GameBoard.BOARD_SIZE - distanceFromCenter) * 5;
        
        // Ưu tiên các vị trí gần quân đối phương (để chặn)
        priority += countNeighbors(row, col, GameBoard.HUMAN) * 15;
        
        // Ưu tiên các vị trí gần quân mình (để tấn công)
        priority += countNeighbors(row, col, GameBoard.AI) * 10;
        
        return priority;
    }

    /**
     * Đếm số quân lân cận của một loại
     */
    private int countNeighbors(int row, int col, char player) {
        int count = 0;
        for (int i = Math.max(0, row - 1); i <= Math.min(GameBoard.BOARD_SIZE - 1, row + 1); i++) {
            for (int j = Math.max(0, col - 1); j <= Math.min(GameBoard.BOARD_SIZE - 1, col + 1); j++) {
                if (i == row && j == col) continue;
                if (board.getCell(i, j) == player) {
                    count++;
                }
            }
        }
        return count;
    }

    private boolean hasNeighbor(int row, int col, int radius) {
        for (int i = Math.max(0, row - radius); i <= Math.min(GameBoard.BOARD_SIZE - 1, row + radius); i++) {
            for (int j = Math.max(0, col - radius); j <= Math.min(GameBoard.BOARD_SIZE - 1, col + radius); j++) {
                if (i == row && j == col) continue;
                if (board.getCell(i, j) != GameBoard.EMPTY) {
                    return true;
                }
            }
        }
        return false;
    }

    private int minimaxWithAlphaBeta(int depth, int alpha, int beta, boolean isMaximizing) {
        nodesEvaluated++;
        
        // Kiểm tra kết thúc sớm
        if (depth == 0) {
            return evaluateBoardFast();
        }
        
        char winner = checkGameResult();
        if (winner == GameBoard.AI) {
            return 100000 + depth;
        } else if (winner == GameBoard.HUMAN) {
            return -100000 - depth;
        } else if (board.isBoardFull()) {
            return 0;
        }

        if (isMaximizing) {
            int maxScore = Integer.MIN_VALUE;
            List<int[]> candidateMoves = getCandidateMoves();
            
            for (int[] move : candidateMoves) {
                int i = move[0], j = move[1];
                if (board.getCell(i, j) == GameBoard.EMPTY) {
                    board.setCell(i, j, GameBoard.AI);
                    int score = minimaxWithAlphaBeta(depth - 1, alpha, beta, false);
                    board.setCell(i, j, GameBoard.EMPTY);
                    
                    maxScore = Math.max(score, maxScore);
                    alpha = Math.max(alpha, score);
                    
                    if (beta <= alpha) {
                        break;
                    }
                }
            }
            return maxScore;
        } else {
            int minScore = Integer.MAX_VALUE;
            List<int[]> candidateMoves = getCandidateMoves();
            
            for (int[] move : candidateMoves) {
                int i = move[0], j = move[1];
                if (board.getCell(i, j) == GameBoard.EMPTY) {
                    board.setCell(i, j, GameBoard.HUMAN);
                    int score = minimaxWithAlphaBeta(depth - 1, alpha, beta, true);
                    board.setCell(i, j, GameBoard.EMPTY);
                    
                    minScore = Math.min(score, minScore);
                    beta = Math.min(beta, score);
                    
                    if (beta <= alpha) {
                        break;
                    }
                }
            }
            return minScore;
        }
    }

    /**
     * Hàm đánh giá nhanh (đơn giản hóa)
     */
    private int evaluateBoardFast() {
        int score = 0;
        
        // Đánh giá nhanh bằng cách đếm các chuỗi tiềm năng
        score += evaluatePotential(GameBoard.AI);
        score -= evaluatePotential(GameBoard.HUMAN);
        
        return score;
    }

    /**
     * Đánh giá tiềm năng tấn công cho một người chơi
     */
    private int evaluatePotential(char player) {
        int potential = 0;
        int[] dx = {1, 0, 1, 1};
        int[] dy = {0, 1, 1, -1};

        for (int i = 0; i < GameBoard.BOARD_SIZE; i++) {
            for (int j = 0; j < GameBoard.BOARD_SIZE; j++) {
                if (board.getCell(i, j) == player) {
                    for (int dir = 0; dir < 4; dir++) {
                        int consecutive = countConsecutive(i, j, dx[dir], dy[dir], player);
                        if (consecutive >= 2) {
                            potential += consecutive * consecutive * 10; // Ưu tiên chuỗi dài
                        }
                    }
                }
            }
        }
        return potential;
    }

    private char checkGameResult() {
        // Kiểm tra nhanh - chỉ kiểm tra xung quanh các quân mới
        for (int i = 0; i < GameBoard.BOARD_SIZE; i++) {
            for (int j = 0; j < GameBoard.BOARD_SIZE; j++) {
                if (board.getCell(i, j) == GameBoard.AI && board.checkWin(i, j, GameBoard.AI)) {
                    return GameBoard.AI;
                }
                if (board.getCell(i, j) == GameBoard.HUMAN && board.checkWin(i, j, GameBoard.HUMAN)) {
                    return GameBoard.HUMAN;
                }
            }
        }
        return GameBoard.EMPTY;
    }
    
    public int getNodesEvaluated() {
        return nodesEvaluated;
    }
    
    public void setMaxDepth(int depth) {
        this.maxDepth = depth;
    }
}