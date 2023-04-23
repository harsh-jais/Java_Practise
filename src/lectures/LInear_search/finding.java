package lectures.LInear_search;

public class finding {
    public static void main(String[] args) {
        int[] orr = {12,34,89,67,90,11,76};
        System.out.println(check(orr,990));
    }
    static boolean check(int[] arr, int target){
        boolean flag = false;
        for (int i = 0; i < arr.length; i++) {
            int elem = arr[i];
            if (target == elem){
                flag = true;
            }
        }
        return flag;
    }
}
