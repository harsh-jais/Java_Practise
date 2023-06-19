package Prep.Day_1_11jUne;

import java.util.Scanner;

public class Pallidrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int temp = n;
        int rev = 0;
        while(n>0){
            int rem = n %10;
            rev  = rev*10+rem;
            n = n/10;
        }
        if (temp == rev){
            System.out.println("it is pallindrome");
        }
        else
        {
            System.out.println("it is not a pallindrome");
        }
    }
}
