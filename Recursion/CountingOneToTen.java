package Recursion;

public class CountingOneToTen {
//    static void PrintNumber(int n){
//        if(n==0){
//           return;
//        }
//        System.out.println(n);
//        PrintNumber(n-1);
//
//    }
    static void PrintNumberOpposite(int n){
        if(n==11){
            return;
        }
        System.out.println(n);
        PrintNumberOpposite(n+1);
    }

    static void main() {
        int n=1;
        PrintNumberOpposite(n);
    }
}
