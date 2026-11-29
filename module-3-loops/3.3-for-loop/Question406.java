// Section 3.3 | Q406
import java.util.Scanner;

public class Question406 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter a positive integer (N): ");
        int n = sc.nextInt();

        // Initialize fact variable
        long fact = 1;

        // Runs loop from 1 to N
        for (int i = 1; i <= n; i++) {
            fact = fact * i; // Build current factorial
        }

        // Print final output
        System.out.println("Total factorial: " + fact);

        sc.close();
    }
}
