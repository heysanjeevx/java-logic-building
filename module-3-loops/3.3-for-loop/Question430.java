// Section 3.3 | Q430

public class Question430 {
    public static void main(String[] args) {

        // Initialize sum and n variable
        int sum = 0;
        int n = 0;

        // Add numbers until sum exceeds 1000
        for (int i = 1; sum <= 1000; i++) {
            sum = sum + i;
            n = i;
        }

        // Print final N and Sum
        System.out.println("N= " + n + ", Sum= " + sum);
    }
}
