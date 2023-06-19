package Prep.Day_1_11jUne;

import java.util.Scanner;

public class StrongNumber {
    public static void main(String[] args) {

        //strong number
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int ans = 0;
        while(n>0){
            int rem = n %10;
            ans  = ans + fact(rem);
            n = n/10;

        }
        System.out.println(ans);
    }
    static  int fact(int n ){
        int  f = 1;
        for (int i  = 1; i <= n ;i++){
            f = f*i;
        }
        return f;
    }
}
