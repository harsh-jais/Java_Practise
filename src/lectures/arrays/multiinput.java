package lectures.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class multiinput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] arr = new int[3][3]; // here 3 is the length of th array
        System.out.println(arr.length); // it gives us length of row
        for (int row = 0 ; row < arr.length; row++){
            for (int col = 0 ; col < arr[row].length ; col++){
                arr[row][col] = sc.nextInt();
            }
        }

        for (int row = 0 ; row < arr.length; row++){
            for (int col = 0 ; col < arr[row].length ; col++){
                System.out.print(arr[row][col] + " ");
            }
            System.out.println();
        }

        for (int row = 0 ; row < arr.length; row++){
            System.out.println(Arrays.toString(arr[row]));
        }


    }
}
