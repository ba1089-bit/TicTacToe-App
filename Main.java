public class Main {

    public static void main(String[] args) {

        char currentPlayer = 'X';
        boolean gameOver = false;
        int turnCount = 0;

        while (!gameOver) {

            System.out.println("Turn " + (turnCount + 1));
            System.out.println("Player " + currentPlayer + " move");

            turnCount++;

            // Sample logic for demo
            if (turnCount == 5) {
                System.out.println("Win Detected!");
                gameOver = true;
            } else if (turnCount == 9) {
                System.out.println("Draw Detected!");
                gameOver = true;
            } else {
                // Switch turn
                if (currentPlayer == 'X') {
                    currentPlayer = 'O';
                } else {
                    currentPlayer = 'X';
                }
            }
        }

        System.out.println("Game Over");
    }
}