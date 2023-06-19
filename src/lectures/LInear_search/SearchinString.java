package lectures.LInear_search;

public class SearchinString {
    public static void main(String[] args) {
        String nam = "harsh";
        char target  = 'j';
        System.out.println(search(nam, target));
    }
    static boolean search(String nm, char target){
        if (nm.length() == 0){
            return false;

        }
        for (int i = 0; i < nm.length() ; i++){
            if (target == nm.charAt(i)) {

                return true;
            }
        }
        return false;
    }
}
