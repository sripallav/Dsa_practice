import java.util.ArrayList;
import java.util.Scanner;
public class Arraylist {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter array element:");

        ArrayList<Integer> list =  new ArrayList<>(5);


        System.out.println("enter how many array element do u want to enter: ");
        int n = sc.nextInt();

        for(int i=0;i<n;i++){
            list.add(sc.nextInt());
        }

        for(int i=0;i<list.size();i++){
            System.out.print(list.get(i) + " ");
        }
    }
    
}
