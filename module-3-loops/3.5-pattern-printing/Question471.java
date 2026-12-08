// Section 3.5 | Q471 (Pattern 11 - Even Star Counts Per Row)
import java.util.Scanner;

public class Question471 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter numbers of rows: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= 2 * i; j++) {
                System.out.print( "*");
            }
            System.out.println();
        }
        sc.close();
    }
}
