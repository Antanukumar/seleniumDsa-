package preinst;

public class armstrong {
    
    public static void main(String[] args) {

        int num = 371;
        int originalNum = num;
        int result = 0;
        int digitCount = 0;

        while (originalNum != 0) {
            originalNum /= 10;
            digitCount++;
        }

        originalNum = num;
        while (num != 0) {
            int digit = num % 10;
            result += (int) Math.pow(digit, digitCount);
            num /= 10;
        }

        if (result == originalNum) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not an Armstrong Number");
        }
    }
}
