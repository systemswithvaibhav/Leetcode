class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        // Count total distinct characters
        int distinct = 0;
        for (int f : freq) {
            if (f > 0) distinct++;
        }

        // Agar pehle se hi <= k hai toh kuch delete nahi karna
        if (distinct <= k) return 0;

        Arrays.sort(freq);

        int deletions = 0;
        int toRemove = distinct - k;

        for (int f : freq) {
            if (f > 0 && toRemove > 0) {
                deletions += f;
                toRemove--;
            }
        }

        return deletions;
    }
}