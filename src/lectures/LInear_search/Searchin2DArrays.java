package lectures.LInear_search;

import java.util.Arrays;
import java.util.concurrent.LinkedTransferQueue;

public class Searchin2DArrays {
    public static void main(String[] args) {

        int[][] arr = {
                {1,2,3},
                {3,4,55},
                {55,66,99}
        };
        int target = 99;

        int ans[] = search(arr,target);
        System.out.println(Arrays.toString(ans));
    }
    static int[] search(int[][] two, int target)
    {
        for (int row = 0; row < two.length; row++) {
            for (int col = 0;col < two[row].length ; col++) {
              if (two[row][col] == target){
              return new int[]{row,col};
              }
            }
        }
        return new int[]{-1,-1};

    }

}
