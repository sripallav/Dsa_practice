public class swaptwonumbers {

    public static void main(String [] args){

        int a = 10;
        int b = 20;

        swap(a,b);
        swap(8,9);
    }


    static void swap(int a, int b){

        int temp = a;
        a = b;
        b = temp;

        System.out.println("a is : " + a);
        System.out.println("b is : " + b);


        
        
    }
    
}
