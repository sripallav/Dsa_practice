import java.util.Scanner;
public class findmaxelement {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter size of array elements: ");
        int size = sc.nextInt();
        int [] arr = new int[size];

        
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }


       int result = maxarr(arr);
       System.out.print("max is: " + result);

    }

    static int maxarr(int [] arr){

        int maxval = arr[0];

        for(int i=0;i<arr.length;i++){
        
            if(arr[i]>maxval){

                maxval = arr[i];
        }
    }

    return maxval;



        
    }

    
}
