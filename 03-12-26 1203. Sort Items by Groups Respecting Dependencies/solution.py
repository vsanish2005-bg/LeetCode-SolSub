from collections import deque


class Solution:
    def sortItems(self, n, m, group, beforeItems):
        # Give every ungrouped item its own unique group.
        for item in range(n):
            if group[item] == -1:
                group[item] = m
                m += 1

        # Graph 1: item-level dependencies.
        item_graph = [[] for _ in range(n)]
        item_indegree = [0] * n

        # Graph 2: dependencies between groups.
        # Sets prevent duplicate group-to-group edges.
        group_graph = [set() for _ in range(m)]
        group_indegree = [0] * m

        for v in range(n):
            for u in beforeItems[v]:
                # u must appear before v.
                item_graph[u].append(v)
                item_indegree[v] += 1

                # A cross-group dependency also constrains group order.
                gu, gv = group[u], group[v]
                if gu != gv and gv not in group_graph[gu]:
                    group_graph[gu].add(gv)
                    group_indegree[gv] += 1

        def topo_sort(graph, indegree, size):
            queue = deque(
                node for node in range(size)
                if indegree[node] == 0
            )
            order = []

            while queue:
                node = queue.popleft()
                order.append(node)

                for neighbor in graph[node]:
                    indegree[neighbor] -= 1
                    if indegree[neighbor] == 0:
                        queue.append(neighbor)

            # If not every node was processed, the graph has a cycle.
            return order if len(order) == size else []

        item_order = topo_sort(item_graph, item_indegree, n)
        group_order = topo_sort(group_graph, group_indegree, m)

        # Both levels must admit a topological ordering.
        if len(item_order) != n or len(group_order) != m:
            return []

        # Bucket items in item-topological order, preserving their
        # relative order inside each group.
        items_by_group = [[] for _ in range(m)]
        for item in item_order:
            items_by_group[group[item]].append(item)

        # Concatenate complete groups in group-topological order.
        result = []
        for g in group_order:
            result.extend(items_by_group[g])

        return result
