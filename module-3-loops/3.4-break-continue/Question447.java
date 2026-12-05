// Section 3.4 | Q447
import java.util.Scanner;

public class Question447 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive integer (N): ");
        int n = sc.nextInt();

        for (int i = n + 1; ; i++) {
            int temp = i;
            int count = 0;
            int sum = 0;

            while (temp > 0) {
                count++;
                temp = temp / 10;
            }

            temp = i;

            while (temp > 0) {
                int digit = temp % 10;
                sum = sum + (int) Math.pow(digit, count);
                temp = temp / 10;
            }

            if (sum == i) {
                System.out.println(i);
                break;
            }
        }
        sc.close();
    }
}
