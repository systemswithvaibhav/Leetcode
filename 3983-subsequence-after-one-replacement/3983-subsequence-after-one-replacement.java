class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) return false;

        // pref[i] = earliest index in t available for s[i] after greedily matching s[0..i-1]
        int[] pref = new int[n];
        int j = 0;
        for (int i = 0; i < n; i++) {
            pref[i] = j;
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j < m) {
                j++; // Matched s[i] at index j, next char starts at j + 1
            } else {
                j = m + 1; // Cannot match s[0..i]
            }
        }

        // If s is already a subsequence of t with 0 replacements
        if (j <= m) return true;

        // suff[i] = latest index in t available for s[i] before greedily matching s[i+1..n-1]
        int[] suff = new int[n];
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            suff[i] = j;
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j >= 0) {
                j--; // Matched s[i] at index j, previous char must end at or before j - 1
            } else {
                j = -2; // Cannot match s[i..n-1]
            }
        }

        // Check if replacing s[i] leaves at least one valid character in t between pref[i] and suff[i]
        for (int i = 0; i < n; i++) {
            if (pref[i] <= suff[i]) {
                return true;
            }
        }

        return false;
    }
}