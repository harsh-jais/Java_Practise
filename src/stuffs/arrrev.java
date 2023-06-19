package stuffs;

import java.util.Arrays;

public class arrrev {
    public static void main(String[] args) {
        int[] ar = {13,33,34,23};
        int[] jr = new int[ar.length];

        for (int i = ar.length-1; i >= 0; i--){
            for (int j = 0; j< ar.length; j++){
                ar[i] = jr[j];
            }
        }
        System.out.println(Arrays.toString(jr));
    }
}
