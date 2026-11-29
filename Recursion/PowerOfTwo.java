package Recursion;

public class PowerOfTwo {
    static int PowerOfTwo(int n ){
        // Base Case
        if(n==0){
            return 1;
        }
        // Recursive call.
        int ans=2*PowerOfTwo(n-1);
        return ans;
    }
    static void main() {
        int n=5;
        System.out.println(PowerOfTwo(n));
    }
}
