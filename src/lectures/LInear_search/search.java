package lectures.LInear_search;

public class search {
    public static void main(String[] args) {
        int[] arr = {18,12,9,14,77,50};
        int target = 99;
        int ans = linearsearch(arr,target);
        System.out.println(ans);

    }
    static int linearsearch(int[] arr , int target){
        if (arr.length == 0){
            return -1;
        }
        for (int index = 0; index < arr.length; index++){
            int element = arr[index];
            if (element == target){
                return index;

            }
        }
        //if the element is not found in the array
        return -1;

    }
}
