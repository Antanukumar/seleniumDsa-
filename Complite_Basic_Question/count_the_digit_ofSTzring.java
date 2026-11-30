
import  java.util.*;

public class count_the_digit_ofSTzring {

    public static void main(String[] args) {
        

        String str="antanu is a good boy 1111";

        int count=0;

        for(char ch:str.toCharArray()){

            if(Character.isDigit(ch)){


                count++;

            }


        }
        
            System.out.println("digit :"+count);
    }
    
}
