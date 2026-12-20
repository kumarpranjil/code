import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long maxSum = 0;
        long minSum = 0;

        Deque<Integer> stack = new ArrayDeque<>();

        // 1. Sum of all subarray maximums
        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || nums[stack.peek()] <= nums[i])) {
                int mid = stack.pop();
                int prevGreater = stack.isEmpty() ? -1 : stack.peek();
                long count = (long) (mid - prevGreater) * (i - mid);
                maxSum += count * nums[mid];
            }
            stack.push(i);
        }

        stack.clear();

        // 2. Sum of all subarray minimums
        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || nums[stack.peek()] >= nums[i])) {
                int mid = stack.pop();
                int prevSmaller = stack.isEmpty() ? -1 : stack.peek();
                long count = (long) (mid - prevSmaller) * (i - mid);
                minSum += count * nums[mid];
            }
            stack.push(i);
        }

        return maxSum - minSum;
    }
}