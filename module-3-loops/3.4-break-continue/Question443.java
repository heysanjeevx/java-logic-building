// Section 3.4 | Q443
import java.util.Scanner;

public class Question443 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("- - - Number Guessing Game - - -");
        int secretNumber = 42;

        while (true) {
            System.out.print("Guess: ");
            int n = sc.nextInt();

            if (n != secretNumber) {
                System.out.println("Try again");
            } else {
                System.out.println("Correct!");
                break;
            }
        }
        sc.close();
    }
}
