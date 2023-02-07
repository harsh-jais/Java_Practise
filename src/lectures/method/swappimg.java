package lectures.method;

public class swappimg {
    public static void main(String[] args) {
     int num1 = 30 ;
      int num2= 40;
      swap(num1,num2);
    }
    static void swap (int a, int b){
        int temp =a;
        a= b;
         b= temp;
        System.out.println(a + " " +  b);

    }
}
