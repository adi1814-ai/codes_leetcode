class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        if (m > n) {
            return false;
        }

        // canMap[oldChar][newChar] = true if oldChar can be replaced by newChar
        boolean[][] canMap = new boolean[128][128];
        for (char[] pair : mappings) {
            canMap[pair[0]][pair[1]] = true;
        }

        for (int i = 0; i <= n - m; i++) {
            boolean matched = true;
            for (int j = 0; j < m; j++) {
                char target = s.charAt(i + j);
                char original = sub.charAt(j);

                if (original != target && !canMap[original][target]) {
                    matched = false;
                    break;
                }
            }
            if (matched) {
                return true;
            }
        }

        return false;
    }
}