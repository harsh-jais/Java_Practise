package Prep.Day_1_11jUne;

public class power {
    public static void main(String[] args) {
        int number = 2;
        int  power = 3;
        int ans = number;
        int result = 1;
       for (int i= 1; i <= power; i++){
           result = result*number;
       }
        System.out.println(result);
    }

}
