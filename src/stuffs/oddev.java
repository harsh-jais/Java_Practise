package stuffs;

public class oddev {
    public static void main(String[] args) {
        for (int i = 2; i < 20 ; i++) {
            if (even(i)== true){
                System.out.println(i + " odd");
            }
        }
    }
    static Boolean even(int n){
        Boolean flag = true;
        if (n%2== 0){
            flag = false;
        }
        return flag;
    }
}
