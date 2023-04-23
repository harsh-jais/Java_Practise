package lectures.arrays;

public class arr {
    public static void main(String[] args) {
        System.out.println(arm(223));
    }
    static boolean arm(int n){
        int og = n ;
        int sum = 0;
        while(n>0){
            int rem = n % 10;
            sum = sum+ rem*rem*rem;
            n = n/10;
        }
        if (sum==og){
            return true;
        }
        return false;
    }
}
