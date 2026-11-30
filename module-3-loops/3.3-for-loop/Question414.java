// Section 3.3 | Q414
import java.util.Scanner;

public class Question414 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter a positive integer (N): ");
        int n = sc.nextInt();

        // Initialize count variable
        int count = 0;

        // Count digits until n becomes 0
        for (; n > 0; n /= 10) {
            count++; // Increment count by 1
        }

        // Print the final output
        System.out.println(count);

        sc.close();
    }
}
