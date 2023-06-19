package lectures.LInear_search.Revsiion;

import java.util.Arrays;

public class Searchin2DArrays {
    public static void main(String[] args) {

        int[][] arr = {
                {23,44,33},
                {233,44,33},
                {445,88,66}
        };
        int target = 4224;
        System.out.println(Arrays.toString(search(arr,target)));
    }

    static int[] search(int[][] ar, int s){


        for (int row  = 0; row<ar.length ; row++){
            for (int col = 0; col < ar[row].length; col++){
                if (ar[row][col]== s){
                    return new int[]{row,col};
                }
            }
        }
        return new int[]{-1,-1};
    }
}
