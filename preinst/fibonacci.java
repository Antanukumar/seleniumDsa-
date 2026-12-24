package preinst;

public class fibonacci {

    public static void main(String[] args) {

        int n=4;
        int n1=0, n2=1;

        for(int i=1; i<=n;i++){
            System.out.println(n1 + " ");

            int sum=n1+n2;
            n1=n2;
            n2=sum;
        }
        
    }
}
