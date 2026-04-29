import java.util.Random;

public class Main {
    public static void main(String[] args) {

        String player1 = "Player 1";
        String player2 = "Player 2";

        char symbol1, symbol2;
        String currentPlayer;

        Random random = new Random();
        int toss = random.nextInt(2); // 0 or 1

        if (toss == 0) {
            currentPlayer = player1;
            symbol1 = 'X';
            symbol2 = 'O';
        } else {
            currentPlayer = player2;
            symbol1 = 'O';
            symbol2 = 'X';
        }

        System.out.println("Toss Result Completed");
        System.out.println(currentPlayer + " starts first.");
        System.out.println(player1 + " Symbol: " + symbol1);
        System.out.println(player2 + " Symbol: " + symbol2);
    }
}