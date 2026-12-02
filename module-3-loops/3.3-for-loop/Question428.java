// Section 3.3 | Q428
import java.util.Scanner;

public class Question428 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter a positive integer (N): ");
        int n = sc.nextInt();

        // Initialize sum and next variable
        int sum = 0;
        int next = 1;

        // Run loop from 1 to N
        for (int i = 1; i <= n; i++) {
            System.out.print(next + " "); // Print current number
            sum = sum + next; // Add current number in sum
            next = next * 10 + 1; // Build next number
        }
        System.out.println(); // For next line
        System.out.println("Sum: " + sum); // Print total sum

        sc.close();
    }
}
