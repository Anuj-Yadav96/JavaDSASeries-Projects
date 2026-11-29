package Recursion.L596061IncludeExclude;

public class
HouseRobberProblem {
    static int solve(int[] nums,int index){
        // base case
        if (index>=nums.length){
            return 0;
        }
        // 1 case hum sambhalenge
        // baki recursion sambhalega
        // mai index wale house par hun
        // mere pass 2 choice hai , include or exclude
        int includeAns=nums[index]+solve(nums,index+2);

        int excludeAns=0+ solve(nums,index+1);

        int finalAns=Math.max(includeAns,excludeAns);
        return finalAns;
    }
    static int Rob(int[] nums){
        int index=0;
        int ans=solve(nums,index);
        return ans;

    }
    static void main() {

        int[] nums={2,7,9,3,1};
        System.out.println(Rob(nums));
    }
}
