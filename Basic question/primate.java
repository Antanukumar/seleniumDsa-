public class primate {

    static void printPrimate(int n) {

        for (int i = 0; i < n; i++) {

            // Print spaces
            for (int j = n - i; j > 1; j--) {
                System.out.print(" ");
            }

            // Print stars
            for (int j = 0; j <= i; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        int n = 11;

        printPrimate(n);
    }
}