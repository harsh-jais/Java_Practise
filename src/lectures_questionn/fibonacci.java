package lectures_questionn;

public class fibonacci {
    public static void main(String[] args) {
        int number = 7;
        int a = 0;
        int b  = 1;
        int sum = a+b;
        for (int i = 2; i <= number ; i++) {
             sum = a + b;
             a =b;
             b = sum;
        }
        System.out.println(sum);
    }
}
