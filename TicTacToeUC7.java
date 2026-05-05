import java.util.Random;

public class TicTacToeUC7 {

    static char[][] board = {
            {'-', '-', '-'},
            {'-', '-', '-'},
            {'-', '-', '-'}
    };

    static char computerSymbol = 'O';

    // Convert slot to row
    public static int getRow(int slot) {
        return (slot - 1) / 3;
    }

    // Convert slot to column
    public static int getCol(int slot) {
        return (slot - 1) % 3;
    }

    // Validate move (UC5)
    public static boolean isValidMove(int row, int col) {
        return (row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == '-');
    }

    // Place move (UC6)
    public static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    // Display board
    public static void displayBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    // UC7: Computer random move
    public static void computerMove() {
        Random random = new Random();
        int slot, row, col;

        do {
            slot = random.nextInt(9) + 1; // 1–9
            row = getRow(slot);
            col = getCol(slot);
        } while (!isValidMove(row, col));

        System.out.println("Computer chose slot: " + slot);
        placeMove(row, col, computerSymbol);
    }

    public static void main(String[] args) {

        System.out.println("Before Computer Move:");
        displayBoard();

        computerMove();

        System.out.println("\nAfter Computer Move:");
        displayBoard();
    }
}