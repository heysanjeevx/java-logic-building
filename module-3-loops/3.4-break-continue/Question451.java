// Section 3.4 | Q451
import java.util.Scanner;

public class Question451 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 10 integers number: ");

        int sum = 0;
        for (int i = 1; i <= 10; i++) {
            int n = sc.nextInt();

            if (n < 0) {
                continue;
            }
            sum = sum + n;
        }
        System.out.println("Sum of positives: " + sum);
        sc.close();
    }
}
