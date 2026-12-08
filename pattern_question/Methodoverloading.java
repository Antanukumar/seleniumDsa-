package pattern_question;

public class Methodoverloading {

    static  void mymethod(String fname){

        System.out.println(fname);
    }

    static  int mymethod(int x,int y){
        return x+y;

    }

    static  double mymethod(double x,double y){
        return x+y;

    }

    public static void main(String[] args) {
        
        mymethod("Antanu thakur");

        int z=mymethod(11,12);

        System.out.println(z);

        double w =mymethod(11.0,12.1);

        System.out.println(w);
    }
    
}
