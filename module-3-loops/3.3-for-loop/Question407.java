// Section 3.3 | Q407
import java.util.Scanner;

public class Question407 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter a positive integer (N): ");
        int n = sc.nextInt();

        double sum = 0;

        // Calculate hormonic series sum
        for (int i = 1; i <= n; i++) {
            sum += (1.0 / i);
        }
        System.out.println("Total harmonic series sum is: " + sum);

        sc.close();
    }
}
