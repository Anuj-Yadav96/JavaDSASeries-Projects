package Recursion.RIVISIONSELF;

public class basic {

    static int fibonacci(int n){

        // base case
        if (n==0||n==1){
            return n;

        }
        int ans=fibonacci(n-2)+fibonacci(n-1);
        return ans;

    }


    static int poweroftwo(int n){
        // base case
        if(n==0){
            return 1;

        }
        // ek case hum baki recursion
        int ans=2*poweroftwo(n-1);
        return ans;
    }


    static int fact(int n){
        // base case
        if (n==0){
            return 1;

        }
        //ek case hum baki recursion
        int fact=n*fact(n-1);
        return  fact;
    }
    static void main() {
        int n=6;
        System.out.println(fibonacci(n));
//        System.out.println(poweroftwo(n));

        //System.out.println(fact(n));
    }

}
