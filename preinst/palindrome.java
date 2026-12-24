package preinst;

public class palindrome {
    public static void main(String[] args) {

        int num =1211;
        int rev=0;
        int originalnum=num;

        while(num!=0){
            int digit =num%10;
            rev=rev*10+digit;
            num/=10;
            
        }

        if(originalnum==rev){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not a Palindrome");
        }
    }
    
}
