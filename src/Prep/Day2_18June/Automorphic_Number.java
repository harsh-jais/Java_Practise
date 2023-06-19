package Prep.Day2_18June;

import java.util.Scanner;

public class Automorphic_Number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n  =  sc.nextInt();
        int sq = n *n;
        if (sq%10 == n){
            System.out.println("automorphic");
        }
        else {
            System.out.println("not automorphic");
        }
    }
}
