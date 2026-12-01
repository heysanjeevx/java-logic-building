// Section 3.3 | Q424
import java.util.Scanner;

public class Question424 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer (N): ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            int sum = 0;

            for (int j = 1; j <= i; j++) {
                if (i % j == 0) {
                    sum += j;
                }
            }
            System.out.println(i + " -> sum of factors: " + sum);
        }
    }
}
