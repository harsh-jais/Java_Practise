package lectures.LInear_search;

public class Searchinrange {
    public static void main(String[] args) {
        int[] nums = { 23,34,232,2,312,3333};
        int target = 23;
        System.out.println(search(nums,target, 1,4));

    }
    static int search (int[] arr , int target, int start, int end ){
        for (int i = start; i <= end ; i++){
            int element = arr[i];

            if (element == target){
                return i;

            }


        }
        return -1;


    }

}
