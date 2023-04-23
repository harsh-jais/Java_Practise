package Prep;

import java.io.CharConversionException;

public class ToggleString {
    public static void main(String[] args) {
        String name  = "sAkShi";
        String temp = "";
        System.out.println(Character.toUpperCase(name.charAt(3)));
        for (int i = 0; i < name.length(); i++){
            if (Character.isUpperCase(name.charAt(i))){
                temp = temp + Character.toLowerCase(name.charAt(i));
            }
            else {
                temp = temp + Character.toUpperCase((name.charAt(i)));
            }
        }
        System.out.println(temp);
    }
}
