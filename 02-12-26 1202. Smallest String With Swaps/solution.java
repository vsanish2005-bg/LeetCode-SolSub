import java.util.*;

class Solution {
    private int[] parent;
    private int[] size;

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]); // Path compression
        }
        return parent[x];
    }

    private void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);

        if (rootA == rootB) {
            return;
        }

        // Union by size: attach the smaller component to the larger one.
        if (size[rootA] < size[rootB]) {
            int temp = rootA;
            rootA = rootB;
            rootB = temp;
        }

        parent[rootB] = rootA;
        size[rootA] += size[rootB];
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        parent = new int[n];
        size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        // Merge all allowed swap pairs.
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        // Group indices by their final representative.
        Map<Integer, List<Integer>> groups = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = find(i);
            groups.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
        }

        char[] result = s.toCharArray();

        // Sort characters within each component and place them at sorted indices.
        for (List<Integer> indices : groups.values()) {
            List<Character> chars = new ArrayList<>();

            for (int index : indices) {
                chars.add(s.charAt(index));
            }

            Collections.sort(indices);
            Collections.sort(chars);

            for (int j = 0; j < indices.size(); j++) {
                result[indices.get(j)] = chars.get(j);
            }
        }

        return new String(result);
    }
}
