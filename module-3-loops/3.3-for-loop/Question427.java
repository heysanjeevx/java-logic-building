// Section 3.3 | Q427
import java.util.Scanner;

public class Question427 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first term (A): ");
        int a = sc.nextInt();
        System.out.print("Enter common ratio (R): ");
        int r = sc.nextInt();
        System.out.print("Enter number of terms (N): ");
        int n = sc.nextInt();

        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum = sum + a;
            a = a * r;
        }
        System.out.println("Total Sum = " + sum);
    }
}
