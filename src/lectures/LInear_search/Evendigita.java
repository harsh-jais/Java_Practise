package lectures.LInear_search;

public class Evendigita {
    public static void main(String[] args) {

        int[] arr  = { 12,33,122,11,22,11};
        System.out.println(findnumbers(arr));
    }

    static int findnumbers(int[] arr ){
        int count = 0;
        for(int nums : arr){
            if (even(nums)){
                count++;
            }
        }
        return count;
    }




    static boolean even(int num){
        int neven = digits(num);
        return neven%2==0;
    }



    static int digits(int num ){

        int count = 0;
        while (num > 0) {

            count++;
            num = num/10;
        }

        return count;
    }

}
