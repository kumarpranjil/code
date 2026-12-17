import java.util.Arrays;

class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        // left[i]: longest arithmetic subarray ending at i
        // right[i]: longest arithmetic subarray starting at i
        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(left, 2);
        Arrays.fill(right, 2);
        left[0] = 1;
        right[n - 1] = 1;

        int ans = 2;

        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            }
            ans = Math.max(ans, left[i]);
        }

        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
            ans = Math.max(ans, right[i]);
        }

        // Try replacing index i
        for (int i = 0; i < n; i++) {
            // Extend left subarray ending at i - 1
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }
            // Extend right subarray starting at i + 1
            if (i + 1 < n) {
                ans = Math.max(ans, right[i + 1] + 1);
            }
            // Bridge left and right around index i
            if (i > 0 && i + 1 < n) {
                int span = nums[i + 1] - nums[i - 1];
                if (span % 2 == 0) {
                    int diff = span / 2;
                    int len = 3;

                    if (i > 1 && nums[i - 1] - nums[i - 2] == diff) {
                        len += left[i - 1] - 1;
                    }
                    if (i + 2 < n && nums[i + 2] - nums[i + 1] == diff) {
                        len += right[i + 1] - 1;
                    }

                    ans = Math.max(ans, len);
                }
            }
        }

        return ans;
    }
}