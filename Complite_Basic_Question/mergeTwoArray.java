public class mergeTwoArray {
public static void main(String[] args) {
    int a[]={1,2,3,4,5, 6};

    int b[]={7,8,9};

    int idex=0;


    int merge[]=new int [a.length+ b.length];

    for(int n:a)


        merge[idex++]=n;

        for(int n:b)


        merge[idex++]=n;

        for(int n:merge)


        System.out.print(n+"");
    


  } 
}
