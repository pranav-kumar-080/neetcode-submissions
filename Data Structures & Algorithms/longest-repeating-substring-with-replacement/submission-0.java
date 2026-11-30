class Solution {
    public static int findMax(int [] freq){
        int res = 0;
        for(int i:freq){
            res = Math.max(i,res);
        }
        return res;
    }
    public int characterReplacement(String s, int k) {
       int n = s.length();
       int freq[] = new int[26];
       int l=0,h=0;
       int res = 0;
       int maxi = Integer.MIN_VALUE;

       while(h<n){
        char ch = s.charAt(h);
        freq[ch-'A']++;
        maxi = Math.max(maxi,freq[ch-'A']);
        if(h-l+1-maxi>k){
            freq[s.charAt(l)-'A']--;
            maxi = findMax(freq);
            l++;
        }
        if(h-l+1-maxi<=k){
            res = Math.max(res,h-l+1);
        }
        h++;
       } 
       return res;
    }
}