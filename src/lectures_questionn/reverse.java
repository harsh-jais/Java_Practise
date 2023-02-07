package lectures_questionn;

import java.util.Scanner;

public class reverse {
    public static void main(String[] args) {
//reverse of a number
        Scanner sc =  new Scanner(System.in);
        int num = sc.nextInt();
        int ans = 0;

        //reverse of a number using for loop
//        for (; num != 0 ; num = num/10){
//            int rem = num%10;
//            ans = ans*10+rem;
//        }

        // rever of a number using while
        while (num > 0){
            int rem =  num % 10;   //this give us last digit of a number
            num = num /10;   //this elimniates the last digit from number

            ans = ans*10+ rem;
        }
        System.out.println(ans);
    }
}
