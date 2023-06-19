package Prep.Day_1_11jUne;

public class fiboon {
    public static void main(String[] args) {
        int  n  =15;
        int a =  0 ;
        int b = 1;
        int sum  =0 ;
        for (int i = 2; i <= 15; i++){
         sum = a+b;
         a = b;
         b = sum;
        }
        System.out.println(sum);
    }
}
