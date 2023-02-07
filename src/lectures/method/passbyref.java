package lectures.method;

public class passbyref {
    public static void main(String[] args) {
   String name = "harsh";
   change(name);
        System.out.println(name);
    }

    static void change(String naam){
        naam = "rahul";

    }
}
