// Section 3.4 | Q452

public class Question452 {
    public static void main(String[] args) {

        for (int i = 1; i <= 50; i++) {
            if (i % 5 == 0) continue;
            System.out.print(i + " ");
        }
    }
}
