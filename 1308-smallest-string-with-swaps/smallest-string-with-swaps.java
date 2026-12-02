import java.util.*;

class Solution {
    static class UnionFind {
        private final int[] parent;
        private final int[] rank;

        UnionFind(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]); // Path compression
            }
            return parent[x];
        }

        void union(int a, int b) {
            int rootA = find(a);
            int rootB = find(b);
            if (rootA == rootB) return;

            if (rank[rootA] < rank[rootB]) {
                parent[rootA] = rootB;
            } else if (rank[rootA] > rank[rootB]) {
                parent[rootB] = rootA;
            } else {
                parent[rootB] = rootA;
                rank[rootA]++;
            }
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        UnionFind uf = new UnionFind(n);

        // 1. Connect swappable indices into components
        for (List<Integer> pair : pairs) {
            uf.union(pair.get(0), pair.get(1));
        }

        // 2. Group indices and characters by component root
        Map<Integer, List<Integer>> indexGroups = new HashMap<>();
        Map<Integer, List<Character>> charGroups = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = uf.find(i);
            indexGroups.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
            charGroups.computeIfAbsent(root, k -> new ArrayList<>()).add(s.charAt(i));
        }

        // 3. Sort characters ascending and place them at sorted indices
        char[] result = new char[n];
        for (int root : indexGroups.keySet()) {
            List<Integer> indices = indexGroups.get(root);
            List<Character> chars = charGroups.get(root);

            Collections.sort(indices);
            Collections.sort(chars);

            for (int i = 0; i < indices.size(); i++) {
                result[indices.get(i)] = chars.get(i);
            }
        }

        return new String(result);
    }
}