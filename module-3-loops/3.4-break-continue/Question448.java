// Section 3.4 | Q448
import java.util.Scanner;

public class Question448 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = 0;

        while (true) {
            System.out.println("\n- - - MENU - - -");
            System.out.println("1. Say Hello");
            System.out.println("2. Print current count");
            System.out.println("3. Reset count");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            if (choice == 1) {
                count++;
                System.out.println("Hello");
            } else if (choice == 2) {
                count++;
                System.out.println("Current count: " + count);
            } else if (choice == 3) {
                count = 0;
                System.out.println("Count reset to 0.");
            } else if (choice == 4) {
                System.out.println("Goodbye.");
                break;
            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }
        sc.close();
    }
}
