package Recursion.L596061IncludeExclude;

public class coinChange2L61 {
    static int solve(int amount,int[] coins,int index){
        // base case
        if(amount==0){
            return 1;  // qki iska matlab hame ek way mil chuka hai .........
        }
        if (amount<0){
            return 0;
        }
        if (index>=coins.length){
            return 0;   // qki hume koi tarika hi nhi mila aur hum index se bahr nikl chuke hai
        }
        //  ek case ham solve karenge baki recursion sambhal
        // maan lo coins ki value 5 hai , and amount ki value 40 hai .
        // agar ,mai 5 coin ko include kar lun, to iska matalab
        // remaining amount 40-5 i.e.35 ho jayega .
        int includekaans=solve(amount-coins[index],coins,index); // index basicalyy uss point ke coin ko dikha raha hai isliye index+1 nhi kiye kiye
        // maanlo amount 40 hai , aur maine current coin ko use nhi kiya
        // iska matalb amount me koi change nhi hua
        // but kyomnki mai cvurrent coin ko exclude kr rha hun ,
        // to mujhe next coin par move karna padega
        int excludekaans=solve(amount,coins,index+1);
        int finalans=includekaans+excludekaans;
        return finalans;


    }
    static int change(int amount, int[] coins){
        int index=0;
        int ans=solve(amount,coins,index);
        return ans;

    }

    static void main() {
        int amount=5;
        int[] coins={1,2,5};
        System.out.println(change(amount,coins));
        

    }


    //  time complexity exponential 2^n
}
