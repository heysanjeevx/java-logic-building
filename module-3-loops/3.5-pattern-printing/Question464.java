// Section 3.5 | Q464 (Pattern 4 - Right-Aligned Inverted Triangle)
import java.util.Scanner;

public class Question464 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();

        // Outer loop for rows
        for (int i = 1; i <= n; i++) {
            // Inner loop for spaces
            for (int j = 1; j < i; j++) {
                System.out.print("  ");
            }
            // Inner loop for stars
            for (int k = 1; k <= n - i + 1; k++) {
                System.out.print(" *");
            }
            System.out.println(); // For next line
        }
    }
}
