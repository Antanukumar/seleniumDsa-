public class count_no_words_splite {
    public static void main(String[] args) {
        
        String words="java is programming number";

        int countWords=words.split("\\s").length;

        System.out.println(countWords);

    }
}
