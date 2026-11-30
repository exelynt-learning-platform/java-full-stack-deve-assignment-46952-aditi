import java.util.Scanner;

public class TicTacToe2D {
    private static final char[][] board = {
        {'1', '2', '3'},
        {'4', '5', '6'},
        {'7', '8', '9'}
    };
    private static char player = 'X';

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int moves = 0;

        while (moves < 9) {
            printBoard();
            System.out.print("Player " + player + ", choose a slot (1-9): ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Enter a number (1-9).");
                scanner.next();
                continue;
            }

            int slot = scanner.nextInt() - 1;
            if (slot < 0 || slot >= 9) {
                System.out.println("Out of range. Choose 1-9.");
                continue;
            }

            int r = slot / 3;
            int c = slot % 3;

            if (board[r][c] == 'X' || board[r][c] == 'O') {
                System.out.println("Slot already taken. Try again.");
                continue;
            }

            board[r][c] = player;
            moves++;

            if (hasWon()) {
                printBoard();
                System.out.println("Player " + player + " wins!");
                scanner.close();
                return;
            }

            player = (player == 'X') ? 'O' : 'X';
        }

        printBoard();
        System.out.println("It's a draw!");
        scanner.close();
    }

    private static boolean hasWon() {
        for (int i = 0; i < 3; i++) {
            // Check rows and columns
            if ((board[i][0] == player && board[i][1] == player && board[i][2] == player) ||
                (board[0][i] == player && board[1][i] == player && board[2][i] == player)) {
                return true;
            }
        }
        // Check diagonals
        return (board[0][0] == player && board[1][1] == player && board[2][2] == player) ||
               (board[0][2] == player && board[1][1] == player && board[2][0] == player);
    }

    private static void printBoard() {
        System.out.println();
        for (int r = 0; r < 3; r++) {
            System.out.println(" " + board[r][0] + " | " + board[r][1] + " | " + board[r][2]);
            if (r < 2) System.out.println("---+---+---");
        }
        System.out.println();
    }
}
