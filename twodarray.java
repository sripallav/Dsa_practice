import java.util.Arrays;
import java.util.Scanner;
public class twodarray {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter elements in array :");

        int [][] arr = new int [3][3];

        for(int row=0;row<arr.length;row++){
            for(int col = 0; col <arr[row].length; col++){
                arr[row][col] = sc.nextInt();
            }   
        }

        //using normal for loop


        // for(int row=0;row<arr.length;row++){
        //     for(int col = 0; col <arr[row].length; col++){

        //         System.out.print(arr[row][col] + " ");

        //     }
        //     System.out.println();

        
      

        //using for each loop

        // for(int [] num : arr){
        //     System.out.println(Arrays.toString(num) + " ");
        // }
        // System.out.println();




        //using arrays.toString

        for(int row=0;row<arr.length;row++){
            System.out.println(Arrays.toString(arr[row]));
        
    }
    System.out.println(" ");

    

}
}
