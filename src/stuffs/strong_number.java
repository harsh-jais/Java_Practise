package stuffs;

import java.util.Scanner;

public class strong_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int number = sc.nextInt();
        int temp = number;
        int sum = 0 ;
        while(number!=0){
            int rem = number%10;
            number /= 10;
//            int ans = fact(rem);

            sum = sum+fact(rem);

        }
        if (sum == temp){
            System.out.println("it is a strong number");
        }
else{
            System.out.println("it is not");
        }
    }



    static int fact(int n){
        int f = 1;
        for (int i = 1; i <= n; i++){
            f = f*i;

        }
        return f;
    }
}
