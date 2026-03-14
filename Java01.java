public class Pattern {
    public static void main(String[] args) {

        int n = 5;

        for (int i = 1; i <= 9; i++) {

            if (i == 1 || i == 9) {
                System.out.println("*");
            }
            else if (i == 2 || i == 8) {
                System.out.println("* *");
            }
            else {
                System.out.println("*   *");
            }
        }

    }
}