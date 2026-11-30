class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;

        int i = 0;
        int j = 0;

        int res = Integer.MAX_VALUE;
        int sum = 0;

        while(i<n){
            if(sum<target){
                sum+=nums[i++];
            }
            else{
                sum-=nums[j++];
                res = Math.min(i-j+1,res);
            }
        }
        while(sum>=target){
            sum-=nums[j++];
        res = Math.min(res,i-j+1);
        }
        if(res == 2147483647){
            return 0;
        }
        return res;
    }
}