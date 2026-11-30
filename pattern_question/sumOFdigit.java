package pattern_question;

public class sumOFdigit {

    public static void main(String[] args) {
        
        int num =325;
        int sum=0;

        while (num>0) {
            sum +=num%10;

            num/=10;
System.out.println(sum);
            
        }
    }
    
}
