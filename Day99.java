
public class Day99 {

    public static void main(String[] args) {
        int n = 20;

        for (int i = 2; i <= n; i++) {
            boolean prima = true;

            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    prima = false;
                    break;
                }
            }

            if (prima) {
                System.out.print(i + " ");
            }
        }
    }
}
