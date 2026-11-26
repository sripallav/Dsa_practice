public class functionoverloading {

    public static void main(String [] args){

        num(5);
        num(8,"sripallav");


    }

    static void num(int a){

        System.out.println(a);
    }

    static void num(int b,String c){

        System.out.println(b  + " " + c);


    }




    
}
