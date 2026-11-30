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
    private int moveCount;

    public TicTacToe() {
        board = new char[BOARD_SIZE][BOARD_SIZE];
        currentPlayer = 'X';
        moveCount = 0;
        initializeBoard();
    }

    private void initializeBoard() {
        char slot = '1';
        for (int r = 0; r < BOARD_SIZE; r++) {
            for (int c = 0; c < BOARD_SIZE; c++) {
                board[r][c] = slot++;
            }
        }
    }

    public void printBoard() {
        System.out.println();
        for (int r = 0; r < BOARD_SIZE; r++) {
            System.out.printf(" %c | %c | %c %n", board[r][0], board[r][1], board[r][2]);
            if (r < BOARD_SIZE - 1) {
                System.out.println("---+---+---");
            }
        }
        System.out.println();
    }

    private boolean isSlotAvailable(int row, int col) {
        return board[row][col] != 'X' && board[row][col] != 'O';
    }

    private boolean checkWin() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            // Check rows and columns
            if ((board[i][0] == currentPlayer && board[i][1] == currentPlayer && board[i][2] == currentPlayer) ||
                (board[0][i] == currentPlayer && board[1][i] == currentPlayer && board[2][i] == currentPlayer)) {
                return true;
            }
        }
        // Check diagonals
        return (board[0][0] == currentPlayer && board[1][1] == currentPlayer && board[2][2] == currentPlayer) ||
               (board[0][2] == currentPlayer && board[1][1] == currentPlayer && board[2][0] == currentPlayer);
    }

    private void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }

    public void play() {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("=== 2D Tic-Tac-Toe ===");
            System.out.println("Enter a slot number (1-9) to place your mark, or 'q' to quit.");
            printBoard();

            while (moveCount < MAX_MOVES) {
                System.out.print("Player " + currentPlayer + ", enter your move (1-9 or 'q'): ");

                // Handle EOF (e.g., Ctrl+D / Ctrl+Z or closed input stream)
                if (!scanner.hasNextLine()) {
                    System.out.println("\nInput stream closed (EOF). Exiting game.");
                    return;
                }

                String input = scanner.nextLine().trim();

                // Handle quit option
                if (input.equalsIgnoreCase("q")) {
                    System.out.println("Player " + currentPlayer + " quit the game. Goodbye!");
                    return;
                }

                // Validate numeric input
                int slot;
                try {
                    slot = Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a number between 1 and 9, or 'q' to quit.");
                    continue;
                }

                // Validate range
                if (slot < 1 || slot > MAX_MOVES) {
                    System.out.println("Out of range. Choose an open slot from 1 to 9.");
                    continue;
                }

                // Map 1-9 to 0-indexed row and column
                int index = slot - 1;
                int row = index / BOARD_SIZE;
                int col = index % BOARD_SIZE;

                // Validate availability
                if (!isSlotAvailable(row, col)) {
                    System.out.println("Slot " + slot + " is already taken. Choose another slot.");
                    continue;
                }

                // Place mark and update game state
                board[row][col] = currentPlayer;
                moveCount++;
                printBoard();

                if (checkWin()) {
                    System.out.println("Player " + currentPlayer + " wins!");
                    return;
                }

                if (moveCount == MAX_MOVES) {
                    System.out.println("It's a draw!");
                    return;
                }

                switchPlayer();
            }
        }
    }

    public static void main(String[] args) {
        TicTacToe game = new TicTacToe();
        game.play();
    }
}
