package Prep.Day_1_11jUne;

import java.util.Scanner;

public class Factoof {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n  = sc.nextInt();
        for (int i  = 1 ;i <= n ; i++){
            if (n%i== 0){
                System.out.println(i + " ");
            }
        }
    }
}
