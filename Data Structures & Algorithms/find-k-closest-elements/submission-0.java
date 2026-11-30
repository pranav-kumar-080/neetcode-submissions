class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {

        int n = arr.length;
        int idx = 0;

        for (int i = 0; i < n - 1; i++) {
            if (arr[i] - x <= 0 && arr[i + 1] - x >= 0) {
                idx = i;
                break;
            }
            if (arr[i] > x) {
                idx = i - 1;
                break;
            }
            idx = i;
        }

        int l = idx;
        int r = idx + 1;

        List<Integer> ans = new ArrayList<>();

        while (ans.size() < k) {

            if (l < 0) {
                ans.add(arr[r++]);
            }
            else if (r >= n) {
                ans.add(arr[l--]);
            }
            else {
                int ld = Math.abs(arr[l] - x);
                int rd = Math.abs(arr[r] - x);

                if (ld <= rd) {
                    ans.add(arr[l--]);
                }
                else {
                    ans.add(arr[r++]);
                }
            }
        }

        Collections.sort(ans);

        return ans;
    }
}