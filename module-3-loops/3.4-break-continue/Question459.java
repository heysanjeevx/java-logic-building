// Section 3.4 | Q459
import java.util.Scanner;

public class Question459 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive integer (N): ");
        int n = sc.nextInt();

        int primeCount = 0;
        for (int i = 2; i <= n; i++) {
            boolean isPrime = true;

            for (int j = 2; j <= i / 2; j++) {
                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (!isPrime) {
                continue;
            }

            System.out.print(i + " ");
            primeCount++;

            if (primeCount == 5) {
                break;
            }
        }
        sc.close();
    }
}
