package stuffs;

public class palindormenu {
    public static void main(String[] args) {
pal(232);
    }
    static  void pal ( int n ){
        int temp = n;
        int sum = 0 ;

       while (n>0){
            int rem = n%10;
            sum = sum*10+rem;
            n = n/10;
        }
        if (temp == sum){
            System.out.println("it is a pllindrome");
        }
        else {
            System.out.println("it is not a plaaindrome");
        }
    }
}
