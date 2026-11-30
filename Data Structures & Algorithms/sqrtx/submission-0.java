class Solution {
    public int mySqrt(int x) {
        long res=0,s=1,e=x;
        while(s<=e){
            long m=(s+e)/2;
            if(m*m==x){
                res=(int)m;
                break;
            }
            else if(m*m<x){
                s=m+1;
                res=m;
            }
            else{
                e=m-1;
            }
        }
        return (int)res;
    }
}