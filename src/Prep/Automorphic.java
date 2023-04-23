package Prep;

public class Automorphic {

    public static void main(String[] args) {
    if (auto(2)){
        System.out.println("automorphic n");
    }
    else {
        System.out.println("it is not automorphic");
    }
    }

    public static boolean auto(int n){
        int temp = n;
        int sq =temp*temp;
        int l = sq%10;
        return temp == l;

    }
}
