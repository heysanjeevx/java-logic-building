// Section 3.4 | Q446
import java.util.Scanner;

public class Question446 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int sum = 0;
        int count = 0;

        while (true) {
            int num = sc.nextInt();

            sum = sum + num;
            count++;

            if (sum > 100) {
                System.out.println("Sum exceeded 100 after " + count + " numbers.");
                System.out.println("Final sum: " + sum);
                break;
            }
        }
        sc.close();
    }
}
