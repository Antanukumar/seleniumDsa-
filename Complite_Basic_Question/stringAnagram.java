import java.util.Arrays;

public class stringAnagram {

    public static void main(String[] args) {
        
String str1="heart";
String str2 ="earth ";


str1=str1.toLowerCase();
str2=str2.toLowerCase();

char[]arr1=str1.toCharArray();

char[]arr2=str2.toCharArray();

Arrays.sort(arr1);
Arrays.sort(arr2);

if(Arrays.equals(arr1, arr2)){
    System.out.println("anagram");
}else{
    System.out.println("not anagram");
}


    }
    
}
