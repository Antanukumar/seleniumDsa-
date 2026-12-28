package Arrayprein;

public class ascenAndHalfDecs {

    static  void printorder(int arr[],int num){

             int temp;
        for(int i=0;i<num-1;i++){

            for(int j = 0;j < num/2; j++){

                if(arr[j]>arr[j+1]){
                    temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;

                }
                
                
            }
            for(int j=num/2;j<num-1;j++){

                  if(arr[j]<arr[j+1]){
                    temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;

                }

            }
           

        }
    }

    public static void main(String[] args) {
        
        int arr[]={7,8,2,31,1};

        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }

        printorder(arr, 0);
        

   

        
    }
    
}
