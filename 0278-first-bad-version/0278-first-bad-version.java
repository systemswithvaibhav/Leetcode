public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int left = 1;
        int right = n;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (isBadVersion(mid)) {
                right = mid;      // bad mila, left side check karo (mid ko bacha ke)
            } else {
                left = mid + 1;   // good mila, right side jaao
            }
        }

        return left;              // yahan left == right hai, wahi answer hai
    }
}