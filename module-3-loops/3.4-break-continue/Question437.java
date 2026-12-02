// Section 3.4 | Q437

public class Question437 {
    public static void main(String[] args) {

        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            sum += i;
            if (sum > 20) break;
        }
        System.out.println(sum); // Output: 21
    }
}
