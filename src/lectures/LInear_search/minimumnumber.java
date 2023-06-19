package lectures.LInear_search;

public class minimumnumber {
    public static void main(String[] args) {

        int[] arr = {23,213,41,312,3};
        System.out.println(mini(arr));
    }

    static int mini(int[] nm){
        int ans = nm[0];
        for (int i = 1; i < nm.length; i++){
            if (nm[i] < ans){
                ans = nm[i];
            }

        }
        return ans;

    }

}
