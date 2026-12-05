// Section 3.4 | Q460
import java.util.Scanner;

public class Question460 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int target = 8;
        boolean found = false;

        System.out.print("Enter integers (0 to stop): ");
        while (true) {
            int num = sc.nextInt();

            if (num == 0) {
                break;
            }

            if (num == target) {
                found = true;
            }
        }

        if (found) {
            System.out.println("Found!");
        } else {
            System.out.println("Not found.");
        }

        sc.close();
    }
}
