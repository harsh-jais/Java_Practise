package Prep.Day_1_11jUne;

import java.util.Scanner;

public class PrimeNumberinrange {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int start = sc.nextInt();
        int end = sc.nextInt();
        for (int i = start; i <= end ;i++){
            if (prime(i)){
                System.out.println(i);
            }
        }
    }
    static boolean prime(int n ){
        Boolean check = true;
        for (int i = 2; i < n ; i++){
            if (n%i == 0){
                check = false;
            }
        }
        return check;

    }

}
