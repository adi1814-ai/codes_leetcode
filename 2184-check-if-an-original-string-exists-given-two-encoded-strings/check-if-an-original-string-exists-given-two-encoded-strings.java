import java.util.HashMap;
import java.util.Map;

class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        Map<Long, Boolean> memo = new HashMap<>();
        return dfs(s1, s2, 0, 0, 0, memo);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff, Map<Long, Boolean> memo) {
        int n = s1.length();
        int m = s2.length();

        if (i == n && j == m) {
            return diff == 0;
        }

        // Pack (i, j, diff + 1000) into a single long key for fast memoization.
        long key = (((long) i) << 24) | (((long) j) << 12) | (long) (diff + 1000);
        Boolean cached = memo.get(key);
        if (cached != null) {
            return cached;
        }

        boolean ans = false;

        // Case 1: s1 has digits starting at i -> expand into any valid length (1, 2, or 3 digits).
        if (i < n && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < n && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff - val, memo)) {
                    ans = true;
                    break;
                }
            }
        }
        // Case 2: s2 has digits starting at j -> expand into any valid length.
        else if (j < m && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < m && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff + val, memo)) {
                    ans = true;
                    break;
                }
            }
        }
        // Case 3: diff < 0 means s1 has "extra" unmatched wildcard characters ahead of s2.
        else if (diff < 0) {
            if (j < m && dfs(s1, s2, i, j + 1, diff + 1, memo)) {
                ans = true;
            }
        }
        // Case 4: diff > 0 means s2 has "extra" unmatched wildcard characters ahead of s1.
        else if (diff > 0) {
            if (i < n && dfs(s1, s2, i + 1, j, diff - 1, memo)) {
                ans = true;
            }
        }
        // Case 5: diff == 0 -> both pointers must match the exact same character.
        else {
            if (i < n && j < m && s1.charAt(i) == s2.charAt(j)) {
                ans = dfs(s1, s2, i + 1, j + 1, 0, memo);
            }
        }

        memo.put(key, ans);
        return ans;
    }
}