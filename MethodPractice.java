
public class MethodPractice {

   public static int findmax(int a,int b){

      if(a>b){

         return a;
      }

      else{

         return b;
      }



   }


   public static boolean iseven(int n){

      if(n%2==0){

         return true;
      }

      else{

         return false;
      }
   }





public static void main(String [] args){

   // int a = findmax(10,50);
   // System.out.println("max is: " + a);
   // int b = findmax(69,80);
   // System.out.println("max is: " + b);

   boolean res = iseven(5);
   System.out.print(res);
   
   




}

}
