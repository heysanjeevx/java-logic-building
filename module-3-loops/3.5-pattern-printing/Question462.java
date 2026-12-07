// Section 3.5 | Q462 (Pattern 2 - Left-Aligned Inverted Triangle)
import java.util.Scanner;

public class Question462 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();

        // Outer loop for rows
        for (int i = 1; i <= n; i++) {

            // Inner loop for stars
            for (int j = n; j >= i; j--) {
                System.out.print("* ");
            }
            System.out.println(); // For next line
        }
    }
}
