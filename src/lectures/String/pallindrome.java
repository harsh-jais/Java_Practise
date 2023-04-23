package lectures.String;

public class pallindrome {
    public static void main(String[] args) {
        boolean flag = false;
        String a = "naman";
        for (int i = 0 ; i < a.length()-1; i++){
            for (int j = a.length()-1; j >= 0 ; j--) {
               if (a.charAt(i) == a.charAt(j)){
                  flag = true;
               }
            }
        }
        if (flag){
            System.out.println("it is a palindrome");
        }
        else {
            System.out.println("i is not a pallindrome");
        }
    }
}
