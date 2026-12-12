class Solution {
    public static int helper(int [] nums,int idx,int end,int [] dp){
        if(idx>end){
            return 0;
        }
        if(dp[idx]!=-1){
            return dp[idx];
        }
        
        int s1=nums[idx]+helper(nums,idx+2,end,dp);
        int s2=helper(nums,idx+1,end,dp);
        dp[idx]=Math.max(s1,s2);
        return dp[idx];
    }
    public int rob(int[] nums) {
        int n=nums.length;
        int [] arr1=new int[n];
        int [] arr2=new int[n];

        if(n==1){
            return nums[0];
        }
        Arrays.fill(arr1,-1);
        Arrays.fill(arr2,-1);
        return Math.max(helper(nums,0,n-2,arr1),helper(nums,1,n-1,arr2));
    }
}