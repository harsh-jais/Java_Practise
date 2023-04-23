package lectures.arrays;

import java.util.Arrays;

public class arrmethod {
    public static void main(String[] args) {

        int[] arr = { 12, 34 ,45 ,34 ,45};
        System.out.println(Arrays.toString(arr));
          nusms(arr);
        System.out.println(Arrays.toString(arr));


    }
    static  void nusms(int[] nums){
        nums[2]= 23;
    }
}
