package lectures.method;

public class overloading {
    public static void main(String[] args) {
        harsh((27));
        harsh("jaiswal");
    }
    static void harsh(int a){
        System.out.println(a);
    }

    static  void harsh(String name){
        System.out.println(name);
    }
}
