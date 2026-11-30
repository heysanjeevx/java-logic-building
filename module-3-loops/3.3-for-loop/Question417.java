// Section 3.3 | Q417
import java.util.Scanner;

public class Question417 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input N from user
        System.out.print("Enter a positive integer (N): ");
        int n = sc.nextInt();

        // Check every number from 1 to N
        for (int num = 1; num <= n; num++) {
            int temp = num;
            int digits = 0;

            // Count total digits in current number
            while (temp > 0) {
                digits++;
                temp = temp / 10;
            }

            temp = num;
            int sum = 0;

            // Calculate sum of each digit raised to digits power
            while (temp > 0) {
                int digit = temp % 10;
                sum = sum + (int) Math.pow(digit, digits);
                temp = temp / 10;
            }

            // Print num if it is an Armstrong number
            if (sum == num) {
                System.out.println(num + " ");
            }
        }
        sc.close();
    }
}
