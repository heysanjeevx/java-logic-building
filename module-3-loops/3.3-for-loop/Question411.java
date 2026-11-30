// Section 3.3 | Q411
import java.util.Scanner;

public class Question411 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter a positive integer (N): ");
        int n = sc.nextInt();

        // Initialize reverse variable
        int reverse = 0;
        for (; n > 0; n /= 10) {
           int digit = n % 10; // Extract last digit
           reverse = (reverse * 10) + digit; // Reverse current digit
        }
        // Print final output
        System.out.println(reverse);

        sc.close();
    }
}
