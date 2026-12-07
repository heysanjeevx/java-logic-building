// Section 3.5 | Q461 (Pattern 3 - Right-Aligned triangle)
import java.util.Scanner;

public class Question463 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();

        // Outer loop for rows
        for (int i = 1; i <= n; i++) {
            // Inner loop for spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }
            // Inner loop for stars
            for (int k = 1; k <= i; k++) {
                System.out.print(" *");
            }
            System.out.println(); // For next line
        }
    }
}