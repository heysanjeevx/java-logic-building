// Section 3.4 | Q441

public class Question441 {
    public static void main(String[] args) {

        // Runs loop from 1 to 10
        for (int i = 1; i <= 10; i++) {
            // Stop immediately when 7 is reached
            if (i == 7) {
                break;
            }
            System.out.print(i + " ");
        }
    }
}
