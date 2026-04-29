import java.util.Random;

public class Main {

    public static boolean isValidMove(char[][] board, int row, int col) {
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }
        return board[row][col] == '-';
    }

    public static void displayBoard(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void computerMove(char[][] board) {
        Random random = new Random();

        while (true) {
            int slot = random.nextInt(9) + 1; // 1 to 9

            int row = (slot - 1) / 3;
            int col = (slot - 1) % 3;

            if (isValidMove(board, row, col)) {
                board[row][col] = 'O';
                System.out.println("Computer selected slot: " + slot);
                break;
            }
        }
    }

    public static void main(String[] args) {

        char[][] board = {
            {'X', '-', '-'},
            {'-', '-', '-'},
            {'-', '-', '-'}
        };

        computerMove(board);

        System.out.println("Updated Board:");
        displayBoard(board);
    }
}