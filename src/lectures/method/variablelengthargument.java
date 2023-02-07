package lectures.method;

import java.util.Arrays;

public class variablelengthargument {
    public static void main(String[] args) {
       main(32,345,3,23,2,342,3423,23);

    }
    static void main(int ...v){ //varaible length argument
        System.out.println(Arrays.toString(v));
    }
}
