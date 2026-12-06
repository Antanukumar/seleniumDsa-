public class Max_min {

    public static void main(String[] args) {
        
        int num []={41,5,2,6,3,8,10};

        int Max=num[0];
        int Min=num[0];
for(int n:num){
        if(n >Max){
            Max=n;

        }else if(n<Min){
            Min=n;

        }}
        System.out.println(Max);
        System.out.println(Min);
    }
    
}
