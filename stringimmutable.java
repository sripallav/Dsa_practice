//String Example.........................
import java.util.Arrays;
public class stringimmutable {

    public static void main(String []args){

        String name = "sripallav";
        changename(name);
        System.out.println(name);


        //array example mutable............................................

        int [] arr = {1,2,3,9,4,5};
        change(arr);
        System.out.println(Arrays.toString(arr));
        

    }

    static void changename(String namm){
        namm = "varun";

    }

    static void change(int [] numbers){
        numbers[0] = 99;


    }
    
}



