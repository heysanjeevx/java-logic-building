// Section 3.4 | Q454
import java.util.Scanner;

public class Question454 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;

        System.out.print("Enter 5 integers: ");
        for (int i = 1; i <= 5; i++) {
            int n = sc.nextInt();

            if (n == 0) continue;
            sum = sum + n;
        }
        System.out.println("Sum of non-zero numbers: " + sum);
        sc.close();
    }
}
