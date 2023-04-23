package lectures.method;

public class flaggg {
    public static void main(String[] args) {
    for (int i = 1 ; i <= 100 ; i++){
       if (check(i) == true){
           System.out.print(i + " ");
       }
    }
    }
    static Boolean check(int n){

        boolean flag = true;
        for (int i = 2; i < n ; i++){
            if (n % i == 0) {
                flag = false;
                break;
            }
        }
       return flag;

    }
}
