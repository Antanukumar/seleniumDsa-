public class armstrongNUM {
    public static void main(String[] args) {
        int num = 153;

        int origninal = num;

        int original = num;

        int sum = 0;

        while (num > 0) {

            int digit = num % 10;

            sum = sum + digit * digit * digit;

            num /= 10;

        }
        if (original == sum) {

            System.out.println("Armstrong num");

        } else {
            System.out.println("Not Armstrong num");
        }
    }

}
