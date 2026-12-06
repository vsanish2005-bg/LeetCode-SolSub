import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        for (int[] pair : pairs) {
            int from = pair[0];
            int to = pair[1];

            graph.computeIfAbsent(from, k -> new ArrayDeque<>()).addLast(to);
            degree.put(from, degree.getOrDefault(from, 0) + 1);
            degree.put(to, degree.getOrDefault(to, 0) - 1);
        }

        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : degree.entrySet()) {
            if (entry.getValue() == 1) {
                start = entry.getKey();
                break;
            }
        }

        // Iterative Hierholzer's algorithm.
        Deque<Integer> stack = new ArrayDeque<>();
        List<Integer> reversedPath = new ArrayList<>();
        stack.addLast(start);

        while (!stack.isEmpty()) {
            int node = stack.peekLast();
            Deque<Integer> outgoing = graph.get(node);

            if (outgoing != null && !outgoing.isEmpty()) {
                stack.addLast(outgoing.removeLast());
            } else {
                reversedPath.add(stack.removeLast());
            }
        }

        int[][] answer = new int[pairs.length][2];
        int index = 0;

        for (int i = reversedPath.size() - 1; i > 0; i--) {
            answer[index][0] = reversedPath.get(i);
            answer[index][1] = reversedPath.get(i - 1);
            index++;
        }

        return answer;
    }
}