class Solution {
    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();
        int n = arr.length;
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] == 'H') {
                // Already fed by a bucket on its left
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }

                // Prefer placing a bucket to the right so it can potentially feed i + 2
                if (i + 1 < n && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    buckets++;
                } 
                // Otherwise, must place a bucket to the left
                else if (i > 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    buckets++;
                } 
                // Surrounded by 'H' or boundaries on both sides
                else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}