package Prep.Day2_18June;

public class PerfectSquare {

    public static void main(String[] args) {

        int n = 10 ;


            int x  = (int)Math.sqrt(n);
            int  ans = x*x;
            if (ans==n){
                System.out.println("perfect square");
            }
            else {
                System.out.println("not perfect");
            }



    }
}
