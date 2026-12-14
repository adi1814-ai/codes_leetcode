class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int total = 0;

        // 1. Normal pyramids: apex at top (r, c), expanding downward (r + 1)
        int[][] normalDp = new int[m][n];
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r == m - 1 || c == 0 || c == n - 1) {
                        normalDp[r][c] = 1;
                    } else {
                        int below = Math.min(
                            normalDp[r + 1][c],
                            Math.min(normalDp[r + 1][c - 1], normalDp[r + 1][c + 1])
                        );
                        normalDp[r][c] = 1 + below;
                    }
                    if (normalDp[r][c] > 1) {
                        total += normalDp[r][c] - 1;
                    }
                }
            }
        }

        // 2. Inverse pyramids: apex at bottom (r, c), expanding upward (r - 1)
        int[][] inverseDp = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r == 0 || c == 0 || c == n - 1) {
                        inverseDp[r][c] = 1;
                    } else {
                        int above = Math.min(
                            inverseDp[r - 1][c],
                            Math.min(inverseDp[r - 1][c - 1], inverseDp[r - 1][c + 1])
                        );
                        inverseDp[r][c] = 1 + above;
                    }
                    if (inverseDp[r][c] > 1) {
                        total += inverseDp[r][c] - 1;
                    }
                }
            }
        }

        return total;
    }
}