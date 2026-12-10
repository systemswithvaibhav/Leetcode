import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> valToIdx = new HashMap<>(nums.length);
        for (int i = 0; i < nums.length; i++) {
            valToIdx.put(nums[i], i);
        }

        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];

            int idx = valToIdx.get(oldVal);
            nums[idx] = newVal;

            valToIdx.remove(oldVal);
            valToIdx.put(newVal, idx);
        }

        return nums;
    }
}