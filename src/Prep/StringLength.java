package Prep;

import org.w3c.dom.ls.LSOutput;

public class StringLength {
    public static void main(String[] args) {
        String s = "Sakshi";

        int len= 0;
        for (int i = 0; i < s.length(); i++)
            len++;
        System.out.println(len);
    }
}
