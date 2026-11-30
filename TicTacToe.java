import java.util.Scanner;

public class TicTacToe {
    private static final int BOARD_SIZE = 3;
    private static final int MAX_MOVES = BOARD_SIZE * BOARD_SIZE;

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

                if (slot < 1 || slot > MAX_MOVES) {
                    System.out.println("Out of range. Choose 1-" + MAX_MOVES + ".");
                    continue;
                }

                int row = (slot - 1) / BOARD_SIZE;
                int col = (slot - 1) % BOARD_SIZE;

                if (!isEmptyCell(board[row][col])) {
                    System.out.println("Slot already taken. Try again.");
                    continue;
                }

                board[row][col] = currentPlayer;
                moves++;

                if (checkWin()) {
                    printBoard();
                    System.out.println("Player " + currentPlayer + " wins!");
                    return;
                }

                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }

            printBoard();
            System.out.println("It's a draw!");
        }
    }

    private boolean isEmptyCell(char cell) {
        return Character.isDigit(cell);
    }

    private boolean checkWin() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            if (isWinningLine(board[i][0], board[i][1], board[i][2]) ||
                isWinningLine(board[0][i], board[1][i], board[2][i])) {
                return true;
            }
        }
        return isWinningLine(board[0][0], board[1][1], board[2][2]) ||
               isWinningLine(board[0][2], board[1][1], board[2][0]);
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
    }

    public static void main(String[] args) {
        new TicTacToe().play();
    }
}
