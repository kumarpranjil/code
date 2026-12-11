class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();

        if (n > m) return false;

        int[] left = new int[n];
        int[] right = new int[n];

        // Prefix matches
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) j++;
            if (j == m) left[i] = m;
            else left[i] = j++;
        }

        // Already a subsequence
        if (left[n - 1] != m) return true;

        // Suffix matches
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) j--;
            if (j < 0) right[i] = -1;
            else right[i] = j--;
        }

        // Try replacing one character
        for (int i = 0; i < n; i++) {
            int L = (i == 0) ? -1 : left[i - 1];
            int R = (i == n - 1) ? m : right[i + 1];

            if (L >= R) continue;

            // Is there any character between L and R in t?
            if (L + 1 < R) return true;
        }

        return false;
    }
}