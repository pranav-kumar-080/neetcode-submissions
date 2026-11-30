class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int low=0,high=matrix.length-1,idx=-1;
        while(low<=high){
            int mid=(low+high)/2;
            int ele=matrix[mid][0];
            if(ele==target){
                return true;
            }
            else if(ele>target){
                high=mid-1;
            }
            else{
                idx=mid;
                low=mid+1;
            }
        }
        if(idx==-1){
            return false;
        }
        low=0;
        high=matrix[0].length-1;
        while(low<=high){
            int mid=(low+high)/2;
            int ele=matrix[idx][mid];
            if(ele==target){
                return true;
            }
            else if(ele<target){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return false;
    }
}