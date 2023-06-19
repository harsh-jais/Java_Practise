public class re {
    public static void main(String[] args) {
        int n = 21332;
        int sum  = 0;
        while(n>0){
            int rem  = n %10;
            sum = sum*10+rem;
            n = n/10;
        }
        System.out.println(sum);
    }
}
