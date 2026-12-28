package Arrayprein;

import java.util.*;


public class removeduplicte {

    public static void main(String[] args) {
        
        int arr[]={1,2,3,4,5,6,78,9,1,2,3,4};
            Set hash_set=new HashSet<>();

        for(int i=0;i<arr.length;i++){

        

            hash_set.add(arr[i]);

        }
        System.out.println(hash_set);
    }
    
}
