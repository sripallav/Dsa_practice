public class maximumnumberarrary {
    
    public static void main(String [] args){

        int [] arr = {88,26,69,222,344,99};
        int result = maximumnum(arr);
        System.out.print(result);


    }

    static int maximumnum(int [] arr){

        int max = arr[0];

        for(int i=0;i<arr.length;i++){

            if(arr[i] > max){
                max = arr[i];
            }
            
            
        }
        return max;

       
    }
}
