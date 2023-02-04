package lectures_questionn;

import java.util.Scanner;

public class three_number_largest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a= sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int max = a;
        if (b > max){
            max = b;
        }
        if (c > max){
            max = c;
        }
        System.out.println(max);


        System.out.println(Math.max(a, Math.max(b,c))); // using math.max function



        int maxx = 0;
        if (a>b){
            maxx = a;
        } else if (b >a ) {
            maxx = b ;

        }
        if (maxx < c){
            maxx = c;

        }
        System.out.println(max);
    }


}
