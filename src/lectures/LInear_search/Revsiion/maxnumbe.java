package lectures.LInear_search.Revsiion;

public class maxnumbe {
    public static void main(String[] args) {
        int[] arr = { 23,344,23,23,22,99};
        System.out.println(min(arr));
    }
    static int min(int[] arr ){
        int temp = arr[0];
        for (int i = 1; i < arr.length; i++){
            if (arr[i] < temp){
             temp = arr[i];
            }
        }
        return temp;

    }
}
