// package ArrayQuestion;

public class specificvalue {

boolean ispresent(int arr[],int target){

    for(int i=0;i<arr.length;i++){

        if(arr[i]==target){
            return true;
        }
    }
    return false;
}

    public static void main(String[] args) {
        specificvalue obj=new specificvalue();
        int arr[]={1,2,3,4,5};
        int target=3;

        boolean result=obj.ispresent(arr,target);

        if(result){
            System.out.println("target is present in array");
        }
        else{
            System.out.println("target is not present in array");
        }
    }

}
    

