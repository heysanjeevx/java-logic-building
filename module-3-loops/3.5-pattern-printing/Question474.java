// Section 3.5 | Q474 (Pattern 14 - X Pattern (Cross) )
import java.util.Scanner;

public class Question474 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Take input from user
        System.out.print("Enter numbers of rows: ");
        int n = sc.nextInt();

        int totalRows = 2 * n - 1;

        // Outer loop for rows
        for (int i = 1; i <= totalRows; i++) {
            // Inner loop for columns
            for (int j = 1; j <= totalRows; j++) {
                // Print '*' on main diagonal (i == j) or anti-diagonal (j == 2 * n - i)
                if ((j == i) || (j == 2 * n - i)) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println(); // For next line
        }
        sc.close();
    }
}
