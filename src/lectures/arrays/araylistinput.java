package lectures.arrays;

import java.util.ArrayList;
import java.util.Scanner;

public class araylistinput {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
//        list.add(23);
//        list.add(34);
//        System.out.println(list);

        for (int i =0; i <5; i++){
            list.add(sc.nextInt());
        }
        for (int i =0; i <5; i++){
            System.out.print(list.get(i)+ " ");
        }
        System.out.println();
        System.out.println(list);

    }
}
