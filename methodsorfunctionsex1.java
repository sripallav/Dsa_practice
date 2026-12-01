import java.util.Scanner;

public class methodsorfunctionsex1 {

    public static void main (String [] args) {

        sum();
        sum();


    }

    static void sum() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a value a: ");
        int a = sc.nextInt();
        System.out.println("enter a value b: ");
        int b = sc.nextInt();

        int sum = a+b;
        System.out.println("the sum is: " + sum);


        


    }
    
}
