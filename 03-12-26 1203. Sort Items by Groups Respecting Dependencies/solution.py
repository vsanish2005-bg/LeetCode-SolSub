from collections import deque

class Solution:
    def sortItems(self, n, m, group, beforeItems):
        for i in range(n):
            if group[i] == -1:
                group[i] = m
                m += 1

        item_graph = [[] for _ in range(n)]
        item_indegree = [0] * n
        group_graph = [set() for _ in range(m)]
        group_indegree = [0] * m

        for v in range(n):
            for u in beforeItems[v]:
                item_graph[u].append(v)
                item_indegree[v] += 1
                gu, gv = group[u], group[v]
                if gu != gv and gv not in group_graph[gu]:
                    group_graph[gu].add(gv)
                    group_indegree[gv] += 1

        def topo_sort(graph, indegree, size):
            queue = deque(i for i in range(size) if indegree[i] == 0)
            order = []
            while queue:
                node = queue.popleft()
                order.append(node)
                for nei in graph[node]:
                    indegree[nei] -= 1
                    if indegree[nei] == 0:
                        queue.append(nei)
            return order if len(order) == size else []

        item_order = topo_sort(item_graph, item_indegree, n)
        group_order = topo_sort(group_graph, group_indegree, m)
        if len(item_order) != n or len(group_order) != m:
            return []

        buckets = [[] for _ in range(m)]
        for item in item_order:
            buckets[group[item]].append(item)
        result = []
        for g in group_order:
            result.extend(buckets[g])
        return result
