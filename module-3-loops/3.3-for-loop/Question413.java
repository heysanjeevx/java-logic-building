// Section 3.3 | Q413
import java.util.Scanner;

public class Question413 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter a positive integer (N): ");
        int n = sc.nextInt();

        // Initialize sumDigit variable
        int sumDigit = 0;
        for (; n > 0; n /= 10) {
            int digit = n % 10; // Extract last digit
            sumDigit = sumDigit + digit; // Add digit to sumDigit
        }

        // Print the final output
        System.out.println("Total sum of digit is: " + sumDigit);

        sc.close();
    }
}
