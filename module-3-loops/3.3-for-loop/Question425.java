// Section 3.3 | Q425
import java.util.Scanner;

public class Question425 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer (N): ");
        int n = sc.nextInt();

        for (int i = 2; i <= n; i++) {
            int count = 0;

            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    count++;
                }
            }
            if (count == 0) {
                int temp = i;
                int rev = 0;

                while (temp > 0) {
                    int digit = temp % 10;
                    rev = rev * 10 + digit;
                    temp = temp / 10;
                }

                if (rev == i) {
                    System.out.print(i + " ");
                }
            }
        }
    }
}
