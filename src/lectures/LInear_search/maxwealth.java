package lectures.LInear_search;

public class maxwealth {
    public static void main(String[] args) {

        int[][] arr = {
                {2,3,4},
                {22,11,2},
                {23,2,1}
        };
        System.out.println(maxwlth(arr));

    }
    static int maxwlth(int[][] nums){
       int ans = nums[0][0];


        for(int[] accout: nums ){
            int sum = 0;
            for (int paise: accout) {

                sum = sum + paise;
            }
            if (sum > ans){
                ans = sum;
            }
        }
        return ans;
    }
}
