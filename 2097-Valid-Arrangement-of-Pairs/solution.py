from collections import defaultdict
from typing import List

class Solution:
    def validArrangement(self, pairs: List[List[int]]) -> List[List[int]]:
        graph = defaultdict(list)
        degree = defaultdict(int)

        for start, end in pairs:
            graph[start].append(end)
            degree[start] += 1
            degree[end] -= 1

        # An Eulerian trail starts at the vertex with out-degree
        # exactly one greater than its in-degree. For a circuit,
        # any vertex with an outgoing edge is a valid start.
        start = pairs[0][0]
        for node, difference in degree.items():
            if difference == 1:
                start = node
                break

        # Iterative Hierholzer's algorithm.
        stack = [start]
        reversed_path = []

        while stack:
            node = stack[-1]

            if graph[node]:
                stack.append(graph[node].pop())
            else:
                reversed_path.append(stack.pop())

        reversed_path.reverse()

        return [
            [reversed_path[i], reversed_path[i + 1]]
            for i in range(len(reversed_path) - 1)
        ]