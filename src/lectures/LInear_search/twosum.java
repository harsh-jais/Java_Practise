package lectures.LInear_search;

import java.util.Arrays;

public class twosum {

    public static void main(String[] args) {
        int[] arr  = { 12,12,3,23};
        System.out.println(Arrays.toString(twoSum(arr,15)));


    }





    static int[] twoSum(int[] nums, int target) {


        for(int i = 0; i< nums.length; i++){
            for(int j = i+1; j< nums.length; j++){
                if(nums[i]+nums[j] == target){
                    int a[] = {i,j};
                    return a;
                }
            }
        }
        return null;

    }
}
