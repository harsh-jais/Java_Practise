package lectures.arrays;

public class mav {
    public static void main(String[] args) {
        int[] ss= {23, 34, 123, 234, 333};

        System.out.println(max(ss));

    }
    static int max(int[] arr){
        int maxvalue = arr[0];
        for (int i = 0 ; i < arr.length; i++){
            if (arr[i] > maxvalue ){
                maxvalue = arr[i];
            }
        }
        return maxvalue;
    }
}
