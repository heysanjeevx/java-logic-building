// Section 3.5 | Q472 (Pattern 12 - Odd stars counts per row)
import java.util.Scanner;

public class Question472 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter numbers of rows: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println("*".repeat(2 * i - 1));
        }
        sc.close();
    }
}
