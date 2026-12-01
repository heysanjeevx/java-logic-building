// Section 3.3 | Q419
import java.util.Scanner;

public class Question419 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive integer (N): ");
        int n = sc.nextInt();

        for (int i = 1; i <= 10; i++) {
            int multi = n * i;
            System.out.println(n + " x " + i + " = " + multi);
        }
    }
}
