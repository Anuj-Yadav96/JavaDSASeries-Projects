package Recursion;

public class FibonacciNumber {
    static int fibonacciSeries(int n){
        if(n==0){
            return 0;
        }
        if (n==1){
            return 1;
        }
        int ans=fibonacciSeries(n-1)+fibonacciSeries(n-2);
        return ans;
    }
    static void main() {
        int ans=7;
        System.out.println(fibonacciSeries(ans));

    }
}
