// Section 3.3 | Q429
import java.util.Scanner;

public class Question429 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter a positive integer (N): ");
        int n = sc.nextInt();

        // Initialize count variable
        int count = 0;

        // Run loop from 1 to N
        for (int i = 1; i <= n; i++) {
            if (i % 3 == 0 && i % 7 == 0) { // Check how many number are divisible by both 3 AND 7
                count++; // Increment count by 1
            }
        }

        // Print final output
        System.out.println("Total count: " + count);
        sc.close();
    }
}
