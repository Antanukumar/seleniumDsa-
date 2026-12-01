public class validPAlindrome {
    public static void main(String[] args) {
        
        String str="A Man , aplan camek";

        str= str.toLowerCase();

        int left =0;

        int right=str.length()-1;

        while (left<right) {

            if(!Character.isLetterOrDigit(left)){
                left ++;

            }else if (!Character.isLetterOrDigit(right)) {
                right --;

                
            }
            else if (str.charAt(left)!=str.charAt(right)) {

                System.out.println(false);
                return ;

            }
            else{
                left ++;
                right --;

            }
            
        }
System.out.println(true);

    }
}
