import java.util.InputMismatchException;
import java.util.Scanner;

public class TicTacToe {
    private static final char[] board = {'1', '2', '3', '4', '5', '6', '7', '8', '9'};
    private static final int[][] WINNING_LINES = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8}, // Rows
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, // Columns
            {0, 4, 8}, {2, 4, 6}             // Diagonals
    };

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char currentPlayer = 'X';
        int moves = 0;

        System.out.println("=== Tic-Tac-Toe ===");

        while (true) {
            printBoard();
            int slot = getPlayerMove(scanner, currentPlayer);
            board[slot] = currentPlayer;
            moves++;

            if (checkWin(currentPlayer)) {
                printBoard();
                System.out.println("Player " + currentPlayer + " wins!");
                break;
            }

            if (moves == 9) {
                printBoard();
                System.out.println("It's a draw!");
                break;
            }

            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }
        scanner.close();
    }

    private static void printBoard() {
        System.out.println();
        for (int i = 0; i < 9; i += 3) {
            System.out.println(" " + board[i] + " | " + board[i + 1] + " | " + board[i + 2]);
            if (i < 6) {
                System.out.println("---|---|---");
            }
        }
        System.out.println();
    }

    private static int getPlayerMove(Scanner scanner, char player) {
        while (true) {
            System.out.print("Player " + player + ", choose a slot (1-9): ");
            try {
                int input = scanner.nextInt();
                if (input < 1 || input > 9) {
                    System.out.println("Invalid number. Enter a number between 1 and 9.");
                } else if (board[input - 1] == 'X' || board[input - 1] == 'O') {
                    System.out.println("Slot already taken. Try again.");
                } else {
                    return input - 1;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // Clear invalid token
            }
        }
    }

    private static boolean checkWin(char player) {
        for (int[] line : WINNING_LINES) {
            if (board[line[0]] == player && board[line[1]] == player && board[line[2]] == player) {
                return true;
            }
        }
        return false;
    }
}
