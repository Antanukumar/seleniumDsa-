package twopointer;

import java.util.*;

public class twosum1{

    static boolean twoSum(int []arr, int target){
        Arrays.sort(arr);
        int left =0;

        int right =arr.length-1;
        while (left<right) {

            int sum =arr[left]+arr[right];
            if (sum ==target) {
                return true;

                
            }else if (sum<target) {
                left ++;
                
            }else{
                right --;

            }
            
        }
        return false;
    }

    

    public static void main(String[] args) {
        int arr[]={-1,-2,0,1,2,3,};
        int target=-2;

        if(twoSum(arr, target)){
            System.out.println("true");
        }else{
            System.out.println("false");
        }

    }


}