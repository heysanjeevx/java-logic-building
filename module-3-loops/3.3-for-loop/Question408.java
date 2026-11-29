// Section 3.3 | Q408
import java.util.Scanner;

public class Question408 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter a positive integer (N): ");
        int n = sc.nextInt();

        int sign = 1;
        double sum = 0;

        // Calculate alternating series
        for (int i = 1; i <= n; i++) {
            sum += sign * (1.0 / i);
            sign = -sign;
        }
        System.out.println("Total alternating series is: " + sum);

        sc.close();
    }
}
