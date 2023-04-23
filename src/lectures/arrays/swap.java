package lectures.arrays;

import java.util.Arrays;

public class swap {
    public static void main(String[] args) {
int[] ss = {123,34,23,23};
swap(ss, 1,3);
        System.out.println(Arrays.toString(ss));

    }
    static void swap(int[] arr , int first, int last){
        int temp = arr[first];
        arr[first] = arr[last];
        arr[last] = temp;
    }

}
