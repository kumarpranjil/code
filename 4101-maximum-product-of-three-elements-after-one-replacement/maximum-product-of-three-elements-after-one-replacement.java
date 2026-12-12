import java.util.Arrays;

class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        long a = nums[0], b = nums[1];
        long c = nums[n - 2], d = nums[n - 1];
        final long X = 100_000L;

        long case1 = a * b * X;
        long case2 = c * d * X;
        long case3 = a * d * -X;

        return Math.max(case1, Math.max(case2, case3));
    }
}