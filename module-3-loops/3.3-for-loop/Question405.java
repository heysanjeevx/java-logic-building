// Section 3.3 | Q405
import java.util.Scanner;

public class Question405 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive integer (N): ");
        int n = sc.nextInt();

        int sum = 0;
        for (int i = 1; i <= n; i++) {
            int cube = (i * i * i);
            sum = sum + cube;
        }

        int sum2 = 0;
        for (int i = 1; i <= n; i++) {
            sum2 = sum2 + i;
        }
        int square = sum2 * sum2;

        System.out.println("Square = " + square);
        System.out.println("Sum = " + sum);

        sc.close();
    }
}
