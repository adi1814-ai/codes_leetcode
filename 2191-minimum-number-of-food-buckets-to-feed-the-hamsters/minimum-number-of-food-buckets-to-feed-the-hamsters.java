class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        char[] arr = hamsters.toCharArray();
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] == 'H') {
                // Already fed by a bucket placed to the left (at i - 1)
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }
                // Greedily place a bucket to the right (i + 1) so it can feed the next hamster too
                if (i + 1 < n && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    buckets++;
                } else if (i > 0 && arr[i - 1] == '.') {
                    // Otherwise place it to the left (i - 1)
                    arr[i - 1] = 'B';
                    buckets++;
                } else {
                    // No empty slot adjacent to this hamster
                    return -1;
                }
            }
        }

        return buckets;
    }
}