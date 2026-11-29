package Recursion.L56BasicsREcursion;

public class PrintDigits {
    static void PrintDigits(int n){
        if(n==0){
            return;
        }
        int digit=n%10;
//      System.out.println(digit);
        PrintDigits(n/10);
        System.out.println(digit);
    }
    static void main() {
        int num=1234;
        PrintDigits(num);
    }

}
