// Section 3.4 | Q456
import java.util.Scanner;

public class Question456 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive integer (N): ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            if (i == 1) {
                System.out.print(i + " ");
                continue;
            }

            boolean isPrime = true;

            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    isPrime = false;
                }
            }
            if (isPrime) {
                continue;
            }
            System.out.print(i + " ");
        }
    }
}
