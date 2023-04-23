package stuffs;

public class pall {
    public static void main(String[] args) {
         String name = "naman";
         String rev = "";
         for (int i = name.length()-1; i >= 0; i--){
     rev = rev + name.charAt(i);

         }
if (name.equals(rev)){
    System.out.println("pall");
}
else {
    System.out.println("not pal");
}
    }
}
