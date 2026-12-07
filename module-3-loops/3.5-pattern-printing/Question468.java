// Section 3.5 | Q468 (Pattern 8 - Inverted Full Pyramid (Centered))
import java.util.Scanner;

public class Question468 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();

        // Outer loop for rows
        for (int i = 1; i <= n; i++) {
            // Inner first loop for spaces
            for (int j = 1; j <= i - 1; j++) {
                System.out.print(" ");
            }
            // Inner second loop for stars
            for (int k = 1; k <= 2 * (n - i) + 1; k++) {
                System.out.print("*");
            }
            System.out.println(); // for next line
        }
        sc.close();
    }
}
