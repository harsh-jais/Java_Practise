package Prep.Day_1_11jUne;

import java.util.Scanner;
//wrong code need some improvement
public class primefactor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n  = sc.nextInt();
        for (int i  = 1 ;i <= n ; i++){
            if (n%i == 0){

                for (int j = i; j <= i ; j++){
                    if (isprime(j)){
                        System.out.println(j);
                    }
                }
            }
            // checking prime factor

        }

    }

    static boolean isprime(int n){
        int temp = n ;
        boolean check = true;
        for (int i = 2; i< n; i++){
            if (n%i== 0){
                return false;
            }
        }
        return check;
    }

}
