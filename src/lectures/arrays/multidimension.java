package lectures.arrays;

import java.util.Arrays;

public class multidimension {
    public static void main(String[] args) {

        int[][] arr2d = {
                {5, 2, 3}, // 0th index
                {2, 3, 5},   // 1st index
                {2, 3, 4}  // 2nd index
        };
        int sum = 0;

        for (int i = 0; i < arr2d.length; i++) {
            sum = sum + arr2d[i][i];
        }

        System.out.println(sum);
    }
}