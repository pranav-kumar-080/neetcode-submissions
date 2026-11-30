class Solution {
    public int searchInsert(int[] nums, int target) {
        int n = nums.length;

        int l = 0;
        int h = n-1;

        while(l<=h){
            int mid = l+(h-l)/2;
            if(nums[mid] == target){
                return mid;
            }
            else if(nums[mid]>target){
                h--;
            }
            else{
                l++;
            }
        }
        return l;
    }
}