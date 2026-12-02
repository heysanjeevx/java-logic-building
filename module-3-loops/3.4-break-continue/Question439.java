// Section 3.4 | Q439

public class Question439 {
    public static void main(String[] args) {

        for (int i = 1; i <= 5; i++) {
            System.out.print("A ");
            if (i == 3) break;
            System.out.print("B ");

            // Output: A B A B A
        }
    }
}
