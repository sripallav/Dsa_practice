import java.util.Scanner;
public class functionsPrimenumber {

    public static void main(String [] args){

        Scanner sc = new Scanner(System.in);
        System.out.print("enter a num: ");
        int num = sc.nextInt();

        boolean primeornot = primenumber(num);
        System.out.print(primeornot);



    }

    static boolean primenumber(int num){

        if(num<=1){
            return false;
        }

        for(int i=2;i*i<=num;i++){
            if(num%i==0){
                return false;
            }
        
        }

        return true;  
    }
    
}
