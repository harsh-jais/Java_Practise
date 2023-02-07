package lectures.method;

public class Armstroo {
    public static void main(String[] args) {
        System.out.println(isArm(153));
        for (int i = 100; i < 1000 ; i++) {
            if (isArm(i)){
                System.out.println(i);
            }

        }
    }
    static Boolean isArm(int n){
        int original = n;
        int sum  = 0;
        while (n>0){
            int rem = n%10;
            sum= sum + rem*rem*rem;
            n = n/10;
        }
        return sum == original;
    }
}
