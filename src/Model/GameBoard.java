package Model;

public class GameBoard {
    public static final int BOARD_SIZE = 15;
    public static final int WIN_COUNT = 5;
    public static final char EMPTY = '-';
    public static final char HUMAN = 'X';  // Người chơi là X
    public static final char AI = 'O';     // Máy là O
    
    private char[][] board;
    
    public GameBoard() {
        board = new char[BOARD_SIZE][BOARD_SIZE];
        initializeBoard();
    }
    
    private void initializeBoard() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j] = EMPTY;
            }
        }
    }
    
    public char getCell(int row, int col) {
        return board[row][col];
    }
    
    public void setCell(int row, int col, char player) {
        board[row][col] = player;
    }
    
    public boolean isValidMove(int row, int col) {
        return row >= 0 && row < BOARD_SIZE && col >= 0 && col < BOARD_SIZE && board[row][col] == EMPTY;
    }
    
    public boolean isBoardFull() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j] == EMPTY) {
                    return false;
                }
            }
        }
        return true;
    }
    
    public boolean checkWin(int row, int col, char player) {
        int[] dx = {1, 0, 1, 1};
        int[] dy = {0, 1, 1, -1};

        for (int dir = 0; dir < 4; dir++) {
            int count = 1;
            int r = row + dx[dir];
            int c = col + dy[dir];
            while (r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE && board[r][c] == player) {
                count++;
                r += dx[dir];
                c += dy[dir];
            }

            r = row - dx[dir];
            c = col - dy[dir];
            while (r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE && board[r][c] == player) {
                count++;
                r -= dx[dir];
                c -= dy[dir];
            }

            if (count >= WIN_COUNT) {
                return true;
            }
        }
        return false;
    }
    
    public char[][] getBoard() {
        return board;
    }
    
    public void resetBoard() {
        initializeBoard();
    }
}