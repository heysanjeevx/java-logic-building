// Section 3.4 | Q436

public class Question436 {
    public static void main(String[] args) {

        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (j == 2) continue;
                System.out.print(i + "" + j + " "); // Output: 11 13 21 23 31 33
            }
        }
    }
}
