public class LinearSearch {
    public static void main(String []args){

        int [] nums = {10,40,55,98,645,-889,212,-412,777};

        int target = 212;

        int ans = linearsearch(nums,target);
        System.out.print(ans);

    }


    static int linearsearch(int [] arr,int target){

        if(arr.length==0){
            return -1;
        }

        for(int index = 0;index<arr.length;index++){

            int element = arr[index];

            if(element == target){
                return index;
            }


        }

        return -1;

    }
}
