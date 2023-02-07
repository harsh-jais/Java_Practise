package lectures.method;

import java.util.Scanner;

public class armstrong {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        main(a);
    }

    static void main(int n){
        int sum = 0;
       while(n > 0){
           int rem = n % 10;
           sum = sum + rem * rem * rem;
           n = n/10;
       }
        System.out.println(sum);
        if (n == sum){
            System.out.println("it is a armstrong number");
        }
        else {
            System.out.println("it is not a armstrong");
        }
    }
}
