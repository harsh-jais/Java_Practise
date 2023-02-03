package stuffs;

public class Type_Promotion {
    public static void main(String[] args) {

        int n = 'a';
        System.out.println(n); // here it prints th ASCII value of small 'a'



        byte a = (byte) 400;
        System.out.println(a);


        byte b =100;
        byte c = 124;
        System.out.println(b*c);  //here java automatically converts the b*c value which exceed tha maximum value of byte
        // it is automatically promoting byte into int


    }
}
