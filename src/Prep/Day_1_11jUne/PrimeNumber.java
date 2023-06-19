package Prep.Day_1_11jUne;

import java.util.Scanner;

public class PrimeNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int check =0;
        for (int i = 2 ; i < n ; i++){
            if (n%i == 0 ){
               check = 1;

            }
        }
        if (check == 1){
            System.out.println("it is a not prime number");
        }
        else {
            System.out.println("it is  a prime number");
        }


    }
}
