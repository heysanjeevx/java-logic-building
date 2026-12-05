// Section 3.4 | Q458
import java.util.Scanner;

public class Question458 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive integer (N): ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            if (i % 5 == 0) {
                System.out.println("Skipping " + i);
                continue;
            }

            if (i % 7 == 0){
                System.out.println("Stopping at first multiple of 7: " + i);
                break;
            }
        }
        sc.close();
    }
}
