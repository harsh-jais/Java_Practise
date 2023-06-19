package Prep.Day_1_11jUne;

public class Armsstrong {
    public static void main(String[] args) {

        for (int i = 100; i <=10000; i++){
            if(arms(i)){
                System.out.println(i);
            }
        }

    }
    static  boolean arms(int n) {
        int temp = n ;
        int sum = 0;
        while(n>0){
            int rem = n%10;
            sum = sum + rem*rem*rem;
        n = n/10;
        }
        return  sum==temp;

    }
}
