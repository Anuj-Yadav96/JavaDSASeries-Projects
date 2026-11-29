import java.math.BigInteger;
import java.util.Scanner;

public class TakingIinput {
    static void main() {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the firstNum :");
        int firstnum= sc.nextInt();
        System.out.println("Enter the SecondNum :");
        int SecondNum= sc.nextInt();
        int ans= firstnum+SecondNum;
        System.out.println("The Ans is :"+ans);

        BigInteger bg=sc.nextBigInteger();
        System.out.println("bigInteger :"+bg);

        System.out.println("Enter the flag:");
        boolean flag=sc.nextBoolean();
        System.out.println("Enter the short value :");
        short shortval=sc.nextShort();
        System.out.println("Enter the float value ");
        float floatval=sc.nextFloat();

        System.out.println("the flag :"+flag);
        System.out.println("short :"+shortval);
        System.out.println("floatvalu :"+floatval);

        sc.close(); // sc ek object ka name hai is cassse me 

    }
}
