package String;

public class removebracket {
    public static void main(String[] args) {
        
        String s="(A=B+)-c";

        // String s1="";

        String s1=s.replaceAll("[(){}]", "");

        System.out.println(s1);


    }
    
}
