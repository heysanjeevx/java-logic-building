// Section 3.4 | Q445
import java.util.Scanner;

public class Question445 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive integer (N): ");
        int n = sc.nextInt();

        for (int i = n + 1; ; i++) {
            int count = 0;

            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    count++;
                }
            }
            if (count == 0) {
                System.out.println(i);
                break;
            }
        }
        sc.close();
    }
}
