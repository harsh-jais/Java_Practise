package lectures_questionn;

import java.util.Scanner;

public class while_prime {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int c = 2;
        boolean flag = true;
        while (c<=n){
            if (n%c==0){
                flag = false;
                break;
            }
            c++;
        }
        if (flag == false){
            System.out.println("it is not a prime number");
        }
        else {
            System.out.println("it is a prime number");
        }
    }
}
