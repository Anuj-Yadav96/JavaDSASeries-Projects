package Recursion;

public class JumpGame55 {
    static boolean solve(int[] nums,int index){
        // BASE CASE
        if (index==nums.length-1){ // reached the destination
            return true;
        }
        if (index>=nums.length){ // destinition se bahar nikal gya
            return false;
        }
        // stuck hone wali situation
        if (nums[index]==0){
            return false;
        }
        // EK CASE HAM SOLVE KARENGE .
        // STARTING ME HUM INDEX ZERO PAR HAI
        // AB USS PR YE DEKHNA HAI KI NUMBAER KAUN SA HAI
        // USI KE ACCORDING HUM JUMP KARENGE MAAN LO INDEX 0 PAR NUMBER 2 HAI
        /// TO ISKE CASE HAI KI PAHLE 1 INDEX PAR JAO YA DIRECT INDEX 2 PAR


        int jumpvalue=nums[index];// ye batata hai ki itna max jump possible hai iss position se
        boolean overAllAns=false;
        for (int jump=1;jump<=jumpvalue;jump++){
            boolean recAns=solve(nums,index +jump);
            overAllAns=overAllAns|| recAns;

        }
        return overAllAns;
    }

    static boolean Canjump(int[] nums){
        int index=0;
        return solve(nums,index);
    }
    public static void main(String[] args){
        int[] nums={2,3,1,1,4};
//         int[] nums={3,2,1,0,4};
        System.out.println(Canjump(nums));
    }
}
