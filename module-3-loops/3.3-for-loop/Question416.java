// Section 3.3 | Q416
import java.util.Scanner;

public class Question416 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take two positive integers from user
        System.out.print("Enter first positive integer : ");
        int a = sc.nextInt();
        System.out.print("Enter second positive integer: ");
        int b = sc.nextInt();

        // Find the largest number to start checking multiples
        int max = Math.max(a, b);
        int lcm = max;

        // Check multiples of max from max up to a * b
        for (int i = max; i <= a * b; i += max) {
            if (i % a == 0 && i % b == 0) {
                lcm = i;
                break;
            }
        }
        System.out.println(lcm);
    }
}
