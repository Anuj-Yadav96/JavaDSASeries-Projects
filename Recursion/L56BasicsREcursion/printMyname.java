package Recursion.L56BasicsREcursion;

public class printMyname {
    static void Printname(int n){
        if(n==0){
            return;
        }
        System.out.println("ANUJ YADAV ");
        Printname(n-1);
    }    // TIME COMPLEXITY --> O(n)    ,SPACE COMPLEXITY--> O(n)


    static void print1toN(int n,int count){
        if(count>n){
            return;
        }
        System.out.println(count);
        print1toN(n,count+1);
    }    // TIME COMPLEXITY -->  O(n)    ,SPACE COMPLEXITY--> O(n)


    static void  printNto1(int n,int count){
        // base case
        if(count>n){
            return;
        }

        // R.R
        printNto1(n,count+1);
        // processing block
        System.out.println(count);
    }   // TIME COMPLEXITY -->  O(n)    ,SPACE COMPLEXITY--> O(n)
    public static void main(String[] args) {
        printNto1(10,1);
        //print1toN(10,1);
        //Printname(n);

    }
}
