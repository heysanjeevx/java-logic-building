// Section 3.3 | Q426
import java.util.Scanner;

public class Question426 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first term (A): ");
        int a = sc.nextInt();
        System.out.print("Enter the common difference (D): ");
        int d = sc.nextInt();
        System.out.print("Enter number of terms (N): ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print(a + " "); // Print current term
            a = a + d; // Add common difference
        }
    }
}
