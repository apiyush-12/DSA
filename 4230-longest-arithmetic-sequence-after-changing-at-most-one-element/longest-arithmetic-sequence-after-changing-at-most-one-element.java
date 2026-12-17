class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        int[][] p = new int[n][2];
        int[][] s = new int[n][2];

        for (int i = 0; i < n; i++) {
            p[i][0] = 1;
            s[i][0] = 1;
        }

        // Prefix DP
        for (int i = 1; i < n; i++) {
            int diff = nums[i] - nums[i - 1];
            if (diff == p[i - 1][1]) {
                p[i][0] = p[i - 1][0] + 1;
            } else {
                p[i][0] = 2;
            }
            p[i][1] = diff;
        }

        // Suffix DP
        for (int i = n - 2; i >= 0; i--) {
            int diff = nums[i + 1] - nums[i];
            if (diff == s[i + 1][1]) {
                s[i][0] = s[i + 1][0] + 1;
            } else {
                s[i][0] = 2;
            }
            s[i][1] = diff;
        }

        int res = 1;
        for (int i = 0; i < n; i++) {
            res = Math.max(res, p[i][0]);
            res = Math.max(res, s[i][0]);
        }
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                res = Math.max(res, p[i - 1][0] + 1);
            }
            if (i < n - 1) {
                res = Math.max(res, s[i + 1][0] + 1);
            }
            if (i > 0 && i < n - 1) {
                int d = nums[i + 1] - nums[i - 1];
                if (d % 2 != 0) continue;
                int targetD = d / 2;
                int left = (targetD == p[i - 1][1]) ? p[i - 1][0] : 1;
                int right = (targetD == s[i + 1][1]) ? s[i + 1][0] : 1;
                res = Math.max(res, left + 1 + right);
            }
        }
        return res;
    }
}