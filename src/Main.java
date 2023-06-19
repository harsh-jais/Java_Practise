public class Main {
    public static void main(String[] args) {

        int[][] arr = {
                {1,2,3},
                {3,4,55},
                {55,66,99}
        };
        System.out.println(search(arr,55));


    }


    static String search(int[][] ar,int target){

        for(int[] n :ar){
            for (int j:n){
              if (j == target){
                  String nn = "string found";

                  return nn;
              }
            }
        }

        return "nahi h";


    }
}