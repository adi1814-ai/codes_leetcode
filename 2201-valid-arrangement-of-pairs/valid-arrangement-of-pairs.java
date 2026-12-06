import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int n = pairs.length;
        int[] coords = new int[2 * n];
        for (int i = 0; i < n; i++) {
            coords[2 * i] = pairs[i][0];
            coords[2 * i + 1] = pairs[i][1];
        }

        // Coordinate compression
        Arrays.sort(coords);
        int m = 0;
        for (int i = 0; i < 2 * n; i++) {
            if (i == 0 || coords[i] != coords[i - 1]) {
                coords[m++] = coords[i];
            }
        }

        // Build primitive adjacency list (forward-star)
        int[] head = new int[m];
        Arrays.fill(head, -1);
        int[] to = new int[n];
        int[] next = new int[n];
        int[] degree = new int[m]; // out - in

        for (int i = 0; i < n; i++) {
            int u = Arrays.binarySearch(coords, 0, m, pairs[i][0]);
            int v = Arrays.binarySearch(coords, 0, m, pairs[i][1]);
            to[i] = v;
            next[i] = head[u];
            head[u] = i;
            degree[u]++;
            degree[v]--;
        }

        int start = Arrays.binarySearch(coords, 0, m, pairs[0][0]);
        for (int i = 0; i < m; i++) {
            if (degree[i] == 1) {
                start = i;
                break;
            }
        }

        int[] stack = new int[n + 1];
        int top = 0;
        stack[top++] = start;

        int[][] result = new int[n][2];
        int idx = n - 1;
        int prev = -1;

        while (top > 0) {
            int u = stack[top - 1];
            int edge = head[u];
            if (edge != -1) {
                head[u] = next[edge];
                stack[top++] = to[edge];
            } else {
                top--;
                if (prev != -1) {
                    result[idx][0] = coords[u];
                    result[idx][1] = coords[prev];
                    idx--;
                }
                prev = u;
            }
        }

        return result;
    }
}