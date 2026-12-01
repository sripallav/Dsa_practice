import java.util.Arrays;

public class reversearray {
    public static void main(String args[]){

        int [] arr = {54,553,77,89,90};



        arrayrev(arr);
        System.out.println("After reverse:  " + Arrays.toString(arr));
    }
    

    static void arrayrev(int [] arr){

        int start = 0;
        int end = arr.length-1;

        while(start < end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = arr[start];

            start++;
            end--;
        }

        
    }
    
}
