package lectures_questionn;

import java.util.Scanner;

public class casecheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char ch = sc.next().charAt(0);
        System.out.println(ch);
        if (ch >= 'a' && ch <= 'z'){
            System.out.println("lowercase");
        } else if (ch >= 'A' && ch <= 'Z') {
            System.out.println("Upercase");

        }
        else {
            System.out.println("wrong input");
        }
    }
}
