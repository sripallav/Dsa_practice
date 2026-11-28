import java.util.Arrays;
public class variablelengthargs {
    
    public static void main(String args[]){

        varlength("sripallav","sai","ram","hello");


    }

    static void varlength(String ...v){

        System.out.print(Arrays.toString(v));


    }
}
