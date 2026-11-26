import java.util.Arrays;
import java.util.Scanner;
public class arrays {

    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter size of array: ");
        int size = sc.nextInt();
 
        int [] arr = new int[size];

        for(int i=0;i<arr.length;i++){

            arr[i] = sc.nextInt();
        }

        //using normal fo loop

        for(int i=0;i<arr.length;i++){

            System.out.print(arr[i] + " ");
        }

        System.out.println(" ");

        //using for each loop

        for(int num : arr){
            System.out.print(num + " ");
        }

        System.out.println(" ");


        //using arrays.toString method

        System.out.print(Arrays.toString(arr));


        
       


    }
    
}
