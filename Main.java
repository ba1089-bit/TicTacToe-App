import java.util.Scanner;

public class Main {

    // Method to get slot number
    public static int getSlotInput() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter slot number (1 to 9): ");
        int slot = sc.nextInt();

        return slot;
    }

    public static void main(String[] args) {

        int slotNumber = getSlotInput();

        System.out.println("You selected slot: " + slotNumber);
    }
}