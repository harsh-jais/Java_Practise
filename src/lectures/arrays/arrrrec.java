package lectures.arrays;

import java.util.Arrays;

public class arrrrec {


    public static void main(String[] args) {

        int[] ss= { 1,2,3,232,433};
        reverse(ss);
        System.out.println(Arrays.toString(ss));


    }
    static void reverse (int[] ar ){
        int start = 0;
        int end = ar.length-1;
        while(start < end){
            swap(ar, start, end);
            start++;
            end--;
        }
    }
    static void swap(int[] arr , int first, int last){
        int temp = arr[first];
        arr[first] = arr[last];
        arr[last] = temp;
    }
}
