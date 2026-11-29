import java.util.Scanner;

public class hwloops {


    static void main() {
        // printing counting from 1 to n
        Scanner sc=new Scanner(System.in);
//        int n=sc.nextInt();
//        for (int i=1;i<=n;i++){
//            System.out.println(i);
//        }
        // print counting n to 1
//        for (int i=n;i>=1;i--){
//            System.out.println(i);
//        }
        // sum of 1 to n
//        int sum=0;
//        for (int i=1;i<=n;i++){
//            sum=sum+i;
//        }
//        System.out.println(sum);

        // number from 50 to 100 which are perfectly divisible by 7
        for (int i=50;i<=100;i++){
            if (i%7==0){
                System.out.println(i);
            }

        }





    }
}
