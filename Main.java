public class Main {

    public static boolean checkDraw(char[][] board) {

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                if (board[i][j] == '-') {
                    return false; // Empty cell found
                }
            }
        }

        return true; // No empty cells
    }

    public static void main(String[] args) {

        char[][] board = {
            {'X', 'O', 'X'},
            {'X', 'O', 'O'},
            {'O', 'X', 'X'}
        };

        if (checkDraw(board)) {
            System.out.println("Match Draw!");
        } else {
            System.out.println("Game Still Running");
        }
    }
}