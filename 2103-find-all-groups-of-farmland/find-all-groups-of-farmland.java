import java.util.*;

class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> result = new ArrayList<>();

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (land[r][c] == 1) {
                    int[] bottomRight = new int[]{r, c};
                    dfs(land, r, c, bottomRight);
                    result.add(new int[]{r, c, bottomRight[0], bottomRight[1]});
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }

    private void dfs(int[][] land, int r, int c, int[] bottomRight) {
        if (r < 0 || r >= land.length || c < 0 || c >= land[0].length || land[r][c] == 0) {
            return;
        }

        // Mark cell as visited by turning forested/visited value to 0
        land[r][c] = 0;

        // Track maximum row and column indices for the bottom-right corner
        bottomRight[0] = Math.max(bottomRight[0], r);
        bottomRight[1] = Math.max(bottomRight[1], c);

        // Explore 4 directions
        dfs(land, r + 1, c, bottomRight);
        dfs(land, r - 1, c, bottomRight);
        dfs(land, r, c + 1, bottomRight);
        dfs(land, r, c - 1, bottomRight);
    }
}