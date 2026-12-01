import java.util.Arrays;
public class swaptwonumberarray {

    public static void main(String []args){

        int [] arr = {25,54,66,88,99};

        swap(arr,0,3);

        System.out.print(Arrays.toString(arr));



    }

    static void swap(int[] arr , int index0, int index3){

        int temp = arr[index0];
        arr[index0] = arr[index3];
        arr[index3] = temp;


    }
    
}
