import java.util.Random;
import java.util.Scanner;

public class TicTacToeUC8 {

    static char[][] board = {
            {'-', '-', '-'},
            {'-', '-', '-'},
            {'-', '-', '-'}
    };

    static boolean isHumanTurn = true;
    static boolean gameOver = false;

    static char humanSymbol = 'X';
    static char computerSymbol = 'O';

    // Display board
    public static void displayBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Convert slot to row/col
    public static int getRow(int slot) {
        return (slot - 1) / 3;
    }

    public static int getCol(int slot) {
        return (slot - 1) % 3;
    }

    // Validate move
    public static boolean isValidMove(int row, int col) {
        return (row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == '-');
    }

    // Place move
    public static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    // Check win
    public static boolean checkWin(char symbol) {
        // rows, cols, diagonals
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol)
                return true;
            if (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol)
                return true;
        }
        if (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol)
            return true;
        if (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol)
            return true;

        return false;
    }

    // Check draw
    public static boolean isDraw() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[i][j] == '-')
                    return false;
        return true;
    }

    // Human move
    public static void humanMove() {
        Scanner sc = new Scanner(System.in);
        int slot, row, col;

        do {
            System.out.print("Enter slot (1-9): ");
            slot = sc.nextInt();
            row = getRow(slot);
            col = getCol(slot);

        } while (!isValidMove(row, col));

        placeMove(row, col, humanSymbol);
    }

    // Computer move (random)
    public static void computerMove() {
        Random random = new Random();
        int slot, row, col;

        do {
            slot = random.nextInt(9) + 1;
            row = getRow(slot);
            col = getCol(slot);
        } while (!isValidMove(row, col));

        System.out.println("Computer chose slot: " + slot);
        placeMove(row, col, computerSymbol);
    }

    public static void main(String[] args) {

        while (!gameOver) {

            displayBoard();

            if (isHumanTurn) {
                humanMove();
                if (checkWin(humanSymbol)) {
                    displayBoard();
                    System.out.println("Human Wins!");
                    gameOver = true;
                }
            } else {
                computerMove();
                if (checkWin(computerSymbol)) {
                    displayBoard();
                    System.out.println("Computer Wins!");
                    gameOver = true;
                }
            }

            if (!gameOver && isDraw()) {
                displayBoard();
                System.out.println("It's a Draw!");
                gameOver = true;
            }

            // Switch turn
            isHumanTurn = !isHumanTurn;
        }
    }
}