class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        // leftLen[i]: length of arithmetic subarray ending at i
        // leftDiff[i]: common difference of that subarray (valid when leftLen[i] >= 2)
        int[] leftLen = new int[n];
        int[] leftDiff = new int[n];
        leftLen[0] = 1;

        int ans = 2;
        for (int i = 1; i < n; i++) {
            long diff = (long) nums[i] - nums[i - 1];
            if (i >= 2 && diff == leftDiff[i - 1]) {
                leftLen[i] = leftLen[i - 1] + 1;
            } else {
                leftLen[i] = 2;
            }
            leftDiff[i] = (int) diff;
            // +1 accounts for possibly extending this subarray by one modified element
            ans = Math.max(ans, Math.min(n, leftLen[i] + 1));
        }

        // rightLen[i]: length of arithmetic subarray starting at i
        // rightDiff[i]: common difference moving left-to-right from i (valid when rightLen[i] >= 2)
        int[] rightLen = new int[n];
        int[] rightDiff = new int[n];
        rightLen[n - 1] = 1;

        for (int i = n - 2; i >= 0; i--) {
            long diff = (long) nums[i + 1] - nums[i];
            if (i + 2 < n && diff == rightDiff[i + 1]) {
                rightLen[i] = rightLen[i + 1] + 1;
            } else {
                rightLen[i] = 2;
            }
            rightDiff[i] = (int) diff;
            ans = Math.max(ans, Math.min(n, rightLen[i] + 1));
        }

        // Try replacing nums[i] as a bridge between index i - 1 and index i + 1
        for (int i = 1; i < n - 1; i++) {
            long span = (long) nums[i + 1] - nums[i - 1];
            if (span % 2 != 0) {
                continue;
            }
            long targetDiff = span / 2;

            boolean leftMatches = (i - 1 == 0) || (leftDiff[i - 1] == targetDiff);
            boolean rightMatches = (i + 1 == n - 1) || (rightDiff[i + 1] == targetDiff);

            if (leftMatches && rightMatches) {
                int combined = leftLen[i - 1] + rightLen[i + 1] + 1;
                ans = Math.max(ans, combined);
            } else if (leftMatches) {
                ans = Math.max(ans, leftLen[i - 1] + 2);
            } else if (rightMatches) {
                ans = Math.max(ans, rightLen[i + 1] + 2);
            }
        }

        return ans;
    }
}