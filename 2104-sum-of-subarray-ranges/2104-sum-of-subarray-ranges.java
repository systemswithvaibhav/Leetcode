import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public long subArrayRanges(int[] nums) {
        return sumSubarrayExtremes(nums, true) - sumSubarrayExtremes(nums, false);
    }

    private long sumSubarrayExtremes(int[] nums, boolean findMax) {
        int n = nums.length;
        long total = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || (findMax
                    ? nums[stack.peek()] <= nums[i]
                    : nums[stack.peek()] >= nums[i]))) {

                int mid = stack.pop();
                int left = stack.isEmpty() ? mid + 1 : mid - stack.peek();
                int right = i - mid;

                total += (long) nums[mid] * left * right;
            }
            stack.push(i);
        }

        return total;
    }
}