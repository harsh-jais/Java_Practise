package lectures_questionn;

import java.util.Scanner;

public class occurence {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


    int num =  sc.nextInt();
        System.out.println("number is "  + num);


        int occ = sc.nextInt();
        System.out.println("occure to find" + " " + occ);
        int count = 0;

        for (int i = 1 ; i <= num;i++){
            if (num%10 == occ){   // it gives the last digit
                count++;
            }
            num =num/10;

        }

        if (count != 0 )
        {
            System.out.println(occ + " is repeated " + count + " times");
        }
        else {
            System.out.println("number not found");
        }
    }
}
