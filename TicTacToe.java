import java.util.Scanner;

public class TicTacToe {
    static char[][] board = {
        {'1', '2', '3'},
        {'4', '5', '6'},
        {'7', '8', '9'}
    };
    static char currentPlayer = 'X';

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean gameEnded = false;
        int moves = 0;

        System.out.println("=== JAVA TIC-TAC-TOE ===");

        while (!gameEnded) {
            printBoard();
            System.out.print("Player " + currentPlayer + ", enter a slot number (1-9): ");
            
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Enter a number between 1 and 9.");
                scanner.next();
                continue;
            }

            int slot = scanner.nextInt();

            if (slot < 1 || slot > 9) {
                System.out.println("Invalid slot! Choose between 1 and 9.");
                continue;
            }

            // Convert slot (1-9) to 2D array row and column
            int row = (slot - 1) / 3;
            int col = (slot - 1) % 3;

            if (board[row][col] == 'X' || board[row][col] == 'O') {
                System.out.println("Slot already taken! Try another one.");
                continue;
            }

            // Place the mark
            board[row][col] = currentPlayer;
            moves++;

            // Check win or draw
            if (checkWin()) {
                printBoard();
                System.out.println("🎉 Player " + currentPlayer + " wins!");
                gameEnded = true;
            } else if (moves == 9) {
                printBoard();
                System.out.println("🤝 It's a draw!");
                gameEnded = true;
            } else {
                // Switch turns
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
        }
        scanner.close();
    }

    static void printBoard() {
        System.out.println();
        for (int i = 0; i < 3; i++) {
            System.out.println(" " + board[i][0] + " | " + board[i][1] + " | " + board[i][2]);
            if (i < 2) System.out.println("---+---+---");
        }
        System.out.println();
    }

    static boolean checkWin() {
        // Check rows and columns
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == currentPlayer && board[i][1] == currentPlayer && board[i][2] == currentPlayer) return true;
            if (board[0][i] == currentPlayer && board[1][i] == currentPlayer && board[2][i] == currentPlayer) return true;
        }
        // Check diagonals
        if (board[0][0] == currentPlayer && board[1][1] == currentPlayer && board[2][2] == currentPlayer) return true;
        if (board[0][2] == currentPlayer && board[1][1] == currentPlayer && board[2][0] == currentPlayer) return true;

        return false;
    }
}
