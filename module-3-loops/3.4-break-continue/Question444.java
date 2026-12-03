// Section 3.4 | Q444
import java.util.Scanner;

public class Question444 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive integer (N): ");
        int n = sc.nextInt();

        boolean found = false;

        for (int i = 1; i <= n; i++) {
            if (i % 3 == 0 && i % 7 == 0) {
                System.out.println("First number divisible by both 3 and 7: " + i);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("No number found between 1 and " + n);
        }
        sc.close();
    }
}
