class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int distinct = 0;

        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            if (freq[idx] == 0) {
                distinct++;
            }
            freq[idx]++;
        }

        if (distinct <= k) {
            return 0;
        }

        int[] counts = new int[distinct];
        int pos = 0;
        for (int f : freq) {
            if (f > 0) {
                counts[pos++] = f;
            }
        }

        java.util.Arrays.sort(counts);

        int toRemove = distinct - k;
        int deletions = 0;
        for (int i = 0; i < toRemove; i++) {
            deletions += counts[i];
        }

        return deletions;
    }
}