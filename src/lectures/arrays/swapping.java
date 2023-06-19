package lectures.arrays;

import java.util.Arrays;

public class swapping {
    public static void main(String[] args) {
        int[] arr = { 23,44,11,22,33};
        swap(arr,0,4);
        System.out.println(Arrays.toString(arr));
    }
    static void swap(int[] arr , int s, int e){

        int temp = arr[s];
        arr[s] = arr[e];
        arr[e] = temp;
    }
}
