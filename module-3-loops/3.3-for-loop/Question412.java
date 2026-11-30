// Section 3.3 | Q412
import java.util.Scanner;

public class Question412 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter a positive integer (N): ");
        int n = sc.nextInt();

        // Copy original number and initialize reversed variable
        int original = n;
        int reversed = 0;
        for (; n > 0; n /= 10) {
            int digit = n % 10; // Extract last digit
            reversed = (reversed * 10) + digit; // Reverse current digit
        }

        // Check original and reversed number are equal are not
        if (original == reversed) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a palindrome");
        }
    }
}
