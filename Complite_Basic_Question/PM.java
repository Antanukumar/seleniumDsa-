public class PM {
    public static void main(String[] args) {
        
        int n=36;
        int count =0;


        boolean isprime=n>1;

        for(int i=2;i*i<n;i++){

System.out.println(count);

            if(n%i==0){
                isprime=false;
                count++;
                continue;
                

            }
        }
        if(isprime){

            System.out.println("prime");

        }else{
            System.out.println("Not prime ");
        }
    }
}
