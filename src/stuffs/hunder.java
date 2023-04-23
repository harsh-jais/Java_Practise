package stuffs;

public class hunder {
    public static void main(String[] args) {

        for (int i = 100; i < 1000; i++){
            int orginal = i;
            int sum = 0;
            while(orginal > 0){
                int rem = orginal%10;
                sum = sum + rem *rem *rem;
                orginal = orginal/10;
            }
            if (sum == i){
                System.out.println(i);
            }
        }
    }
}
