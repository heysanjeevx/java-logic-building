// Section 3.5 | Q465 (Pattern 5 - Square (n x n)
import java.util.Scanner;

public class Question465 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();

        // Outer loop for rows
        for (int i = 1; i <= n; i++) {

            // Inner loop for stars
            for (int j = 1; j <= n; j++) {
                System.out.print("* ");
            }
            System.out.println(); // For next line
        }
        sc.close();
    }
}
