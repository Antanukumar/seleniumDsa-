public class reverserstring {

    public static void main(String[] args) {
        

        String str="Antanu is genius boy";

        String rev="";


        for(int i=0;i<str.length();i++){
            rev=str.charAt(i)+rev;

        }
        System.out.println("Reverse String: "+rev);
    }
    
}
