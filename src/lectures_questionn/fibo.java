package lectures_questionn;

import java.util.Scanner;

public class fibo {
    public static void main(String[] args) {
        //find nth fibonacci numbers
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a = 0;
        int b = 1;
        int nt = a + b; //next term
        for (int i = 2 ; i <= n ; i++){
             nt = a + b;
             a = b ;
             b = nt;






        }
        System.out.println(nt);

    }
}
