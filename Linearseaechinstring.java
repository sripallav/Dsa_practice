public class Linearseaechinstring {
    public static void main(String [] args){

        String str = "sripallav";
        char target = 'p';

        boolean result = stringsearch(str,target);
        System.out.print(result);



    }

    static boolean stringsearch(String str,char target){

        if(str.length()==0){
            return false;
        }

        for(int i=0;i<str.length();i++){
            if(target==str.charAt(i)){

                return true;
            }
        }

        return false;


    }
    
}
