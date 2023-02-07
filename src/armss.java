public class armss {
    public static void main(String[] args) {

        //arms strong number betoween 100 and 1000
        for (int i  = 100; i < 1000; i++){
            int original = i;
            int sum = 0;
            while(original > 0){
                int rem = original%10;
                sum = sum+ rem*rem*rem;
                original = original/10;
            }
            if (sum == i){
                System.out.println(i);
            }
        }
    }
}
