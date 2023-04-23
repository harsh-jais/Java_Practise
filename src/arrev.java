import java.util.ArrayList;
import java.util.Arrays;

public class arrev {
    public static void main(String[] args) {

        int[] arr = { 1,2,3,3};
        System.out.println(Arrays.toString(arr));
        for (int i = arr.length-1 ; i >= 0 ; i-- ){
            System.out.print(arr[i] + " ");
        }

    }
}
