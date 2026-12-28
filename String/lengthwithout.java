package String;

public class lengthwithout {
    

    public static void main(String[] args) {
        
        int length=0;

        String s="Antanuthakur";

        for(char c:s.toCharArray()){
            length++;
            System.out.println(length);
        }
    }
}
