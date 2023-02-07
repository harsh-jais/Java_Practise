package lectures_questionn;

public class occ {
    public static void main(String[] args) {

        int num = 34444332;
        int occ  = 4;
        int count = 0;
        for (; num > 0; num= num/10 ){
            if (num%10 == occ){
                count++;
            }
        }
        System.out.println(count);
    }
}
