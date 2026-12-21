class Solution {
    Boolean[][][] memo;
    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        // diff can range from -1000 to +1000
        memo = new Boolean[n + 1][m + 1][2001];
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff) {
        int offset = 1000;
        if (memo[i][j][diff + offset] != null) {
            return memo[i][j][diff + offset];
        }
        int n = s1.length();
        int m = s2.length();
        // Both strings are completely processed
        if (i == n && j == m) {
            return diff == 0;
        }
        // Case 1: Process digits in s1
        if (i < n && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < n && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + num)) {
                    return true;
                }
            }
        }
        // Case 2: Process digits in s2
        if (j < m && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < m && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - num)) {
                    return true;
                }
            }
        }

        // Case 3: s1 has unmatched characters
        if (diff > 0 && j < m && Character.isLetter(s2.charAt(j))) {
            if (dfs(s1, s2, i, j + 1, diff - 1)) {
                return true;
            }
        }
        // Case 4: s2 has unmatched characters
        if (diff < 0 && i < n &&   Character.isLetter(s1.charAt(i))) {
            if (dfs(s1, s2, i + 1, j, diff + 1)) {
                return true;
            }
        }

        // Case 5: Both characters must match
        if (diff == 0 && i < n && j < m && Character.isLetter(s1.charAt(i)) && Character.isLetter(s2.charAt(j))) {
            if (s1.charAt(i) == s2.charAt(j)) {
                if (dfs(s1, s2, i + 1, j + 1, 0)) {
                    return true;
                }
            }
        }
        memo[i][j][diff + offset] = false;
        return false;
    }
}