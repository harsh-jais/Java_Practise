package lectures.LInear_search;

public class maximum_number {
    public static void main(String[] args) {

        int[] ar = {23,2,66,78,454,77,66};
        System.out.println(  max(ar));
    }
    static int max(int[] nm){

        int ans = nm[0];
        for (int i =0;i<nm.length;i++){

            if (nm[i]>ans){
                ans = nm[i];
            }
        }
        return ans;
    }
}
