// Section 3.4 | Q434

public class Question434 {
    public static void main(String[] args) {

        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) continue;
            System.out.print(i + " "); // Output: 1 3 5 7 9
        }
    }
}
