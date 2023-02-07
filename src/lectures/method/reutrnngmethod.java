package lectures.method;

import java.util.Scanner;

public class reutrnngmethod {
    public static void main(String[] args) {
        int sum = add();
        System.out.println(sum);

    }
    static int add(){
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int sum =a+b;

        return sum;
    }
}
