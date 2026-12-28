package String;

public class removeexceptchar {
    public static void main(String[] args) {
        
        String s="Antanus@&83934908* ";

        String s1="s";

        s1=s.replaceAll("[^a-zA-Z]","");

        System.out.println(s1);
    }
    
}
