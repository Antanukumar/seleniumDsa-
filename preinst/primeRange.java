package preinst;

public class primeRange {
    
    public static void main(String[] args) {
        
int num1 = 2;
int num2 = 10;

for (int number = num1; number <= num2; number++) {
    int count = 0;

    for (int i = 2; i <= number / 2; i++) {
        if (number % i == 0) {
            count++;
            break;
        }
    }

    if (number > 1 && count == 0) {
        System.out.println(number + " is a prime number");
    }
}
}
}



