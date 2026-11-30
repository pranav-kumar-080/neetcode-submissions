class Solution {
    public static int find(int [] nums,int idx,int [] dp){
        if(idx>=nums.length){
            return 0;
        }

        if(dp[idx]!=Integer.MIN_VALUE){
            return dp[idx];
        }

        int t = nums[idx]+find(nums,idx+2,dp);
        int nt = find(nums,idx+1,dp);

        return dp[idx] = Math.max(t,nt);
    }
    public int rob(int[] nums) {
        int n = nums.length;
        int dp [] = new int[n];
        Arrays.fill(dp,Integer.MIN_VALUE);
        return find(nums,0,dp);
    }
}
