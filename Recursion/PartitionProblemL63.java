package Recursion;

public class PartitionProblemL63 {


    static boolean solve(int target, int[] nums, int index){
        /// base case
        if (target==0){
            return true;
        }
        if (target<0){
            return false;
        }
        if (index>=nums.length){
            return false;
        }
        // include exclude pattern
        boolean IncludeKaAns=solve(target-nums[index],nums,index+1);
        boolean ExcludeKaAns=solve(target,nums,index+1);

        return IncludeKaAns || ExcludeKaAns;
    }

    static boolean IsPartition(int[] nums){
        int sum=0;
        for (int num:nums){
            sum +=num;
        }

        // YAHI MAI BHUL JATA HU
        if((sum & 1)==1){  // mtlb sum odd hai
            return false;
        }
        int index=0;
        int target= sum/2;

        boolean ans=solve(target,nums,index);
        return ans;



    }
    static void main() {
        int[] nums={1,5,11,5};
        System.out.println(IsPartition(nums));

    }
}
