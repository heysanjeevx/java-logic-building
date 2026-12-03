// Section 3.4 | Q442
import java.util.Scanner;

public class Question442 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int sum = 0;
        for (int i = 1; i <= 5; i++) {
            int num = sc.nextInt();

            if (num < 0) {
                System.out.println("Negative number found. Stopping.");
                break;
            }
            sum = sum + num;
        }
        System.out.println("Sum so far: " + sum);

        sc.close();
    }
}
