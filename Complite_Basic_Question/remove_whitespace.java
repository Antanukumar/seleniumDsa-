public class remove_whitespace {
    public static void main(String[] args) {
        
        String str="Antanu is good";

        String result =str.replaceAll("\\s", "");

        System.out.println(result);
    }
}
