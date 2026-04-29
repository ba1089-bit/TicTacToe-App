import java.util.Scanner;

public class Main {

    // Method to convert slot to row and column
    public static void convertSlot(int slot) {

        int row = (slot - 1) / 3;
        int col = (slot - 1) % 3;

        System.out.println("Row Index: " + row);
        System.out.println("Column Index: " + col);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter slot number (1 to 9): ");
        int slot = sc.nextInt();

        convertSlot(slot);
    }
}