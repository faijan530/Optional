import java.util.Scanner;

public class OptionalAssignment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        // do-while loop will always run at least once
        do {
            System.out.println("=== Welcome Menu ===");
            System.out.println("1. Continue");
            System.out.println("2. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();  // user enters 1 or 2

            if (choice == 1) {
                System.out.println("You chose to continue!\n");
            } else if (choice == 2) {
                System.out.println("Exiting program. Goodbye!");
            } else {
                System.out.println("Invalid choice. Please try again.\n");
            }

        } while (choice != 2); // loop until user enters 2
    }
}
