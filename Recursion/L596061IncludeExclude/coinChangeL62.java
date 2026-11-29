package Recursion.L596061IncludeExclude;
// hum iss quetion ko include exclude se bhheee kar kar skte the
// par wo pahle lec me kiye the isliye yahha dusre method se check karenge
/// iska naam decision making pattern ya try each possibble combination name hai .

public class coinChangeL62 {
    static int solve(int[] coins,int amount){
        // base case
        if(amount==0){
            return 0;
        }
        if (amount<0){
            return Integer.MAX_VALUE;
        }
        // mere pass ek amount hai aur mai iss amount ke liye saare coins ko try karuunga
        // i will make sure that  i am trying each and every possible  to find  the min coins count

        int mini=Integer.MAX_VALUE;
        for (int coin:coins){
            int RecursionKaAns=solve(coins,amount-coin);

            if (RecursionKaAns!=Integer.MAX_VALUE){
                //valid case --> RecursionKaAns!=Integer.MAX_VALUE
                int totalCoinsUsed= RecursionKaAns+1;
                mini=Math.min(mini,totalCoinsUsed);

            }

        }
        return mini;
    }
    static int coinChange(int[] coins,int amount){
        int n=coins.length;
        int ans=solve(coins,amount);
        if (ans==Integer.MAX_VALUE){
            return -1;
        }

        else {
            return ans;
        }
    }
    static void main() {
        int[] coins={1,2,5};
        int amount=11;
        System.out.println(coinChange(coins,amount));

    }   // Time complexity exponential 
}
