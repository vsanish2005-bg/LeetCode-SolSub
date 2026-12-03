import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // Give every ungrouped item its own unique group.
        for (int item = 0; item < n; item++) {
            if (group[item] == -1) {
                group[item] = m;
                m++;
            }
        }

        // Graph 1: item-level dependencies.
        List<List<Integer>> itemGraph = new ArrayList<>();
        int[] itemIndegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        // Graph 2: group-level dependencies.
        List<Set<Integer>> groupGraph = new ArrayList<>();
        int[] groupIndegree = new int[m];
        for (int i = 0; i < m; i++) {
            groupGraph.add(new HashSet<>());
        }

        for (int v = 0; v < n; v++) {
            for (int u : beforeItems.get(v)) {
                // u must appear before v.
                itemGraph.get(u).add(v);
                itemIndegree[v]++;

                // Convert cross-group item dependency into group dependency.
                int gu = group[u];
                int gv = group[v];

                if (gu != gv && groupGraph.get(gu).add(gv)) {
                    // Increment only when the set accepts a new edge.
                    groupIndegree[gv]++;
                }
            }
        }

        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree, n);
        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree, m);

        // Both graphs must be acyclic.
        if (itemOrder.size() != n || groupOrder.size() != m) {
            return new int[0];
        }

        // Preserve item-topological order within each group.
        List<List<Integer>> itemsByGroup = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            itemsByGroup.add(new ArrayList<>());
        }

        for (int item : itemOrder) {
            itemsByGroup.get(group[item]).add(item);
        }

        // Concatenate complete groups in group-topological order.
        int[] result = new int[n];
        int index = 0;

        for (int g : groupOrder) {
            for (int item : itemsByGroup.get(g)) {
                result[index++] = item;
            }
        }

        return result;
    }

    private List<Integer> topoSort(
            List<? extends Iterable<Integer>> graph,
            int[] indegree,
            int size) {

        Deque<Integer> queue = new ArrayDeque<>();
        for (int node = 0; node < size; node++) {
            if (indegree[node] == 0) {
                queue.offer(node);
            }
        }

        List<Integer> order = new ArrayList<>();

        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);

            for (int neighbor : graph.get(node)) {
                indegree[neighbor]--;
                if (indegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        return order;
    }
}
