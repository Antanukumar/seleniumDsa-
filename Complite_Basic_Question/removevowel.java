public class removevowel {

    public static void main(String[] args) {
        
        String str="antanu is good boy";

        String result=str.replaceAll("[AEOUIaeoui]","");

        System.out.println(result);
    }
    
}
