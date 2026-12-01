// Section 3.3 | Q420

public class Question420 {
    public static void main(String[] args) {

        // Outer loop for rows 1 to 10
        for (int i = 1; i <= 10; i++) {
            // Inner loop for columns 1 to 10
            for (int j = 1; j <= 10; j++) {
                System.out.printf("%4d", (i * j));
            }
            System.out.println(); // For next line
        }
    }
}
