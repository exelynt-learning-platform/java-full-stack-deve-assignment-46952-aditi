import java.util.Scanner;

public class TicTacToe2D {
    private static final char[][] board = {
        {'1', '2', '3'},
        {'4', '5', '6'},
        {'7', '8', '9'}
    };
    private static char player = 'X';

    private final char[][] board;
    private char currentPlayer;

    public TicTacToe() {
        this.board = new char[][] {
            {'1', '2', '3'},
            {'4', '5', '6'},
            {'7', '8', '9'}
        };
        this.currentPlayer = 'X';
    }

    public void play() {
        try (Scanner scanner = new Scanner(System.in)) {
            int moves = 0;

            while (moves < MAX_MOVES) {
                printBoard();
                System.out.print("Player " + currentPlayer + ", enter a slot (1-" + MAX_MOVES + ") or 'q' to quit: ");

                if (!scanner.hasNextLine()) {
                    System.out.println("\nInput stream ended. Exiting game.");
                    return;
                }

                String input = scanner.nextLine().trim();
                if (input.equalsIgnoreCase("q")) {
                    System.out.println("Player " + currentPlayer + " quit the game.");
                    return;
                }

                int slot;
                try {
                    slot = Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Enter a number (1-" + MAX_MOVES + ") or 'q' to quit.");
                    continue;
                }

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

    private boolean isWinningLine(char a, char b, char c) {
        return a == currentPlayer && b == currentPlayer && c == currentPlayer;
    }

    private void printBoard() {
        for (int r = 0; r < BOARD_SIZE; r++) {
            System.out.println(" " + board[r][0] + " | " + board[r][1] + " | " + board[r][2]);
            if (r < BOARD_SIZE - 1) {
                System.out.println("---+---+---");
            }
        }
        System.out.println();
    }
}
