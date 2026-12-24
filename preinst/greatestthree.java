package preinst;
public class greatestthree{

    public static void main(String[] args) {
        
        int num1=12;
        int num2=9;

        int num3=14;

        if(num1>num2 && num1>num3){
            System.out.println("num1 is greter then num2 and num 3");
        }

        else if(num2>num3 && num2>num1){
            System.out.println("num2 is greater then num1 and num3");
        }
        else{
            System.out.println("num3 is greater then num1 and num2");
        }

    }

}