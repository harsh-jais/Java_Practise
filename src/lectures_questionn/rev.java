package lectures_questionn;

public class rev {
    public static void main(String[] args) {
        int num = 34234;
        int ans = 0;
        for (; num > 0 ; num = num / 10){
            int rem = num%10;
            ans = ans*10+rem;
        }
        System.out.println(ans);
    }
}
