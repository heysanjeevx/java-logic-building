// Section 3.4 | Q440

public class Question440 {
    public static void main(String[] args) {

        System.out.println("Start");
        for (int i = 1; i <= 5; i++) {
            if (i == 3) break;
            System.out.println(i);
        }
        System.out.println("End");

        // Output:
                // Start
                // 1
                // 2
                // End
    }
}
