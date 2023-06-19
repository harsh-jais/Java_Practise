package lectures.LInear_search.Revsiion;

public class EvenDigital {
    public static void main(String[] args) {
int[] arr = { 12,233,23,12,33};
        System.out.println(Evendigit(arr));


    }
    static int Evendigit(int[] arr){
        int count = 0 ;
        for (int a : arr){
            if (even(a)){
                count++;

            }
        }
        return count;
        
    }
    
    static boolean even(int num ){
        int n = digit(num);
        return n%2==0;
    }
    static  int digit(int n ){
        int count = 0 ;
        while(n>0){
            count ++;
            n=n/10;
        }
        return count;
    }



}
