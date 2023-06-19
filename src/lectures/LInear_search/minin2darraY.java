package lectures.LInear_search;

public class minin2darraY {

    public static void main(String[] args) {
        int[][] arr = {
                {1, 2, 3},
                {3, 4, 55},
                {55, 66, 99}
        };

        System.out.println(min(arr));
    }


    static int min(int[][] num) {
        int m = num[0][0];
        for (int row = 0; row < num.length; row++) {


            for (int col = 0; col < num[row].length; col++) {

                if (num[row][col] < m) {
                    m = num[row][col];
                }


            }

        }
        return m;
    }
}