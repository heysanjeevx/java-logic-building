// Section 3.4 | Q438

public class Question438 {
    public static void main(String[] args) {

        int sum = 0;
        for (int i = 1; i <= 10; i++) {
            if (i % 3 == 0) continue;
            sum += i;
        }
        System.out.println(sum); // Output: 37
    }
}
