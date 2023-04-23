public class primee {
    public static void main(String[] args) {

        for (int i = 2 ; i <= 50 ; i++){
            int flag  =0 ;
            for (int j = i; j >1 ; j--) {

                if (i%j == 0){
                    flag = 1;

                }


            }
            if (flag == 0){
                System.out.println(i);
            }

        }


        }

}
