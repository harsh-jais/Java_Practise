package lectures.arrays;

import java.util.ArrayList;

public class ArraylistExample {
    public static void main(String[] args) {
        //Syntax of ArrayList
        ArrayList<Integer> list = new ArrayList<Integer>();


        list.add(12);
        list.add(32);
        list.add(22);
        list.add(888);
        System.out.println(list);

        list.set(1,44);
        System.out.println();
        System.out.println(list);
        list.remove(3);
        System.out.println(list);



    }
}
