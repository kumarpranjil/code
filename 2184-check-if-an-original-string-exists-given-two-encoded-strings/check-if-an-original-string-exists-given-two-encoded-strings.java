class Solution {
    private static final int OFFSET = 1000;

    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        Boolean[][][] memo = new Boolean[n + 1][m + 1][OFFSET * 2 + 1];
        return dfs(s1, s2, 0, 0, 0, memo);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff, Boolean[][][] memo) {
        int n = s1.length();
        int m = s2.length();

        if (i == n && j == m) {
            return diff == 0;
        }

        Boolean cached = memo[i][j][diff + OFFSET];
        if (cached != null) {
            return cached;
        }

        boolean ans = false;

        // 1. Consume a digit run from s1 (adds to diff)
        if (i < n && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < Math.min(i + 3, n) && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + num, memo)) {
                    ans = true;
                    break;
                }
            }
        }
        // 2. Consume a digit run from s2 (subtracts from diff)
        else if (j < m && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < Math.min(j + 3, m) && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - num, memo)) {
                    ans = true;
                    break;
                }
            }
        }
        // 3. s1 has wildcard length ahead -> advance s2 letter to absorb 1
        else if (diff > 0) {
            if (j < m) {
                ans = dfs(s1, s2, i, j + 1, diff - 1, memo);
            }
        }
        // 4. s2 has wildcard length ahead -> advance s1 letter to absorb 1
        else if (diff < 0) {
            if (i < n) {
                ans = dfs(s1, s2, i + 1, j, diff + 1, memo);
            }
        }
        // 5. Aligned -> both must have a matching letter
        else {
            if (i < n && j < m && s1.charAt(i) == s2.charAt(j)) {
                ans = dfs(s1, s2, i + 1, j + 1, 0, memo);
            }
        }

        return memo[i][j][diff + OFFSET] = ans;
    }
}