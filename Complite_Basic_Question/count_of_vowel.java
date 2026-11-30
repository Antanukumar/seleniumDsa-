public class count_of_vowel {
    public static void main(String[] args) {
        
        String str="antanu is a good Boy";

        int count =0;

        for(int i=0;i<str.length();i++){

            char ch= str.charAt(i);

            if(ch=='a'||ch=='i'||ch=='o'||ch=='u'||ch=='e'){

                count ++;

            }

            System.out.println("Show the values"+count);
        }
    }
    
}
