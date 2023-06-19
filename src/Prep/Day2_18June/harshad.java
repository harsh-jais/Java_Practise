package Prep.Day2_18June;

public class harshad {
    public static void main(String[] args) {
        if (isharsh(25)){
            System.out.println("harshad");
        }
    }
    static Boolean isharsh(int n){

        int temp = n;
        int sum = 0;
        while (n>0){
            int rem   = n %10;
            sum = sum+ rem;
            n = n/10;
        }
        if (temp%sum == 0){
            return true;
        }
        return false;

    }

}
