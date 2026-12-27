

package Arrayprein;

public class reverse {
    public static void main(String[] args) {
        int arr[]={10,20,30,40,50};

        for (int i = 0; i < arr.length; i++) {
            int number = arr[i];
            int rev = 0;

            while (number != 0) {
                int digit = number % 10;
                rev = rev * 10 + digit;
                number = number / 10;
            }

            System.out.println("reverse of the number is:"+rev);
        }
    }
}