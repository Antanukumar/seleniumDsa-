package preinst;

public class primefactor {
    public static void main(String[] args) {
        int num = 12;
        System.out.print("Prime factors of " + num + " are: ");
        for (int i = 2; i <= num; i++) {
            while (num % i == 0) {
                System.out.print(i + " ");
                num /= i;
            }
        }
    }
    
}
