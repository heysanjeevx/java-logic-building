// Section 3.4 | Q457
import java.util.Scanner;

public class Question457 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter integers (-1 to stop): ");

        int sum = 0;
        while (true) {
            int n = sc.nextInt();

            if (n == -1) break;
            if (n < 0) continue;
            sum += n;
        }
        System.out.println("Sum of positives: " + sum);
        sc.close();
    }
}
