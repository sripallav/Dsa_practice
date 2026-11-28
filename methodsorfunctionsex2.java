import java.util.Scanner;
public class methodsorfunctionsex2 {

    public static void main(String []args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("enter a value n: ");
        int n = sc.nextInt();

        boolean evod = evenorodd(n);

        System.out.println(evod);

        
        System.out.print("enter a value s: ");
        int s = sc.nextInt();

        

        boolean evods = evenorodd(s);

        System.out.println(evods);



    }

        static boolean evenorodd(int n) {

            

            if(n%2==0){

                return true;

            }

            else{

                return false;
            }
    }
    
}
