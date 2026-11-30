class Solution {

    public static long find(int[] arr, int val) {
        long res = 0;

        for (int i : arr) {
            res += (i + val - 1) / val;
        }

        return res;
    }

    public int minEatingSpeed(int[] piles, int h1) {

        int l = 1;
        int h = Integer.MIN_VALUE;

        int res = 0;

        for (int i : piles) {
            h = Math.max(h, i);
        }

        while (l <= h) {

            int mid = l + (h - l) / 2;

            long val = find(piles, mid);

            if (val <= h1) {
                res = mid;
                h = mid - 1;
            }
            else {
                l = mid + 1;
            }
        }

        return res;
    }
}