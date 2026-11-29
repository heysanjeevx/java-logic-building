// Section 3.3 | Q409
import java.util.Scanner;

public class Question409 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter a positive integer (N): ");
        int n = sc.nextInt();

        // Initialize total prime counter
        int primeCount = 0;

        // Check each number from 2 to N
        for (int num = 2; num <= n; num++) {
            int factors = 0; // Reset factor counter for current number

            // Count factors fo num from 2 to num-1
            for (int i = 2; i < num; i++) {
                if (num % i == 0) {
                    factors++;
                }
            }

            // Increment primeCount if no factors were found
            if (factors == 0) {
                primeCount++;
            }
        }

        // Print total prime number found
        System.out.println("Total prime number is: " + primeCount);
        sc.close();
    }
}