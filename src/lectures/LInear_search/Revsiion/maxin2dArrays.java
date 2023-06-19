package lectures.LInear_search.Revsiion;

public class maxin2dArrays {
    public static void main(String[] args) {

        int[][] arr = {
                {32,43,23},
                {5,43,23},
                {66,5,32}
        };
        System.out.println(max(arr));
    }
    static int max(int[][] ar){
        int temp = ar[0][0];
        for (int row = 0; row< ar.length; row++){
            for (int col = 0 ; col< ar[row].length; col++){
                if (ar[row][col] > temp){
                    temp = ar[row][col];
                }
            }
        }
        return temp;
    }
}
