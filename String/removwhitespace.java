package String;

import java.util.*;
public class removwhitespace {
    public static void main(String[] args) {
        String s="i am good boy ";

    StringBuffer sb=new StringBuffer();

  

    String[] s1 = s.split("\\s+") ;

        for (String part : s1) {
            sb.append(part);
        }

        System.out.println(sb.toString());
        
    }
      
    
    
    
}
