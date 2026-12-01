// Section 3.3 | Q421
import java.util.Scanner;

public class Question421 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take positive integer N from user
        System.out.print("Enter a positive integer (N): ");
        int n = sc.nextInt();

        // Outer loop runs from 1 up to n / 2
        for (int i = 1; i <= n/2; i++) {

            // Inner loop runs backwards from n - 1 down to i
            for (int j = n - 1; j >= i; j--) {
                if ((i + j) == n) {
                    System.out.println(i + " + " + j + " = " + (i + j));
                }
            }
        }
        sc.close();
    }
}
