// Section 3.3 | Q404
import java.util.Scanner;

public class Question404 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive integer (N): ");
        int n = sc.nextInt();

        int sum = 0;
        for (int i = 1; i <= n; i++) {
            int square = (i * i);
            sum = sum + square;
        }
        System.out.println("Total square: " + sum);

        sc.close();
    }
}
