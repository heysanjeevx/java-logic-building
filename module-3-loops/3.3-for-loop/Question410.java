// Section 3.3 | Q410
import java.util.Scanner;

public class Question410 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter a positive integer (N): ");
        int n = sc.nextInt();
        System.out.print("Enter a digit sum target (K): ");
        int k = sc.nextInt();

        // Initialize counter  for matching numbers
        int count = 0;

        for (int num = 1; num <= n; num++) {
            int temp = num; // copy num
            int digitSum = 0; // reset digit sum for current number

            while (temp > 0) {
                int digit = temp % 10; // Extract last digit
                digitSum += digit; // Add digit to digitSum
                temp /= 10; // Remove last digit
            }

            // Increment count if digitSum matches k
            if (digitSum == k) {
                count++;
            }
        }

        // Print total count
        System.out.println("Total numbers with digit sum " + k + ": " + count);

        sc.close();
    }
}
