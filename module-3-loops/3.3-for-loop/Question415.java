// Section 3.3 | Q415
import java.util.Scanner;

public class Question415 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take two positive integers from user
        System.out.print("Enter first positive integer: ");
        int a = sc.nextInt();
        System.out.print("Enter second positive integer: ");
        int b = sc.nextInt();

        // Initialize hcf and find smaller number
        int hcf = 1;
        int min = Math.min(a, b);

        // Check common divisors from 1 to min
        for (int i = 1; i <= min; i++) {
            if (a % i == 0 && b % i == 0) {
                hcf = i; // Update hcf with largest common divisor found
            }
        }
        System.out.println("HCF (GCD) = " + hcf);

    }
}
