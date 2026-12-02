from collections import defaultdict

class Solution:
    def smallestStringWithSwaps(self, s, pairs):
        n = len(s)

        parent = list(range(n))
        size = [1] * n

        def find(x):
            if parent[x] != x:
                parent[x] = find(parent[x])
            return parent[x]

        def union(a, b):
            root_a = find(a)
            root_b = find(b)

            if root_a == root_b:
                return

            if size[root_a] < size[root_b]:
                root_a, root_b = root_b, root_a

            parent[root_b] = root_a
            size[root_a] += size[root_b]

        # Merge all indices that are allowed to swap.
        for a, b in pairs:
            union(a, b)

        # Collect indices belonging to the same component.
        groups = defaultdict(list)
        for i in range(n):
            groups[find(i)].append(i)

        # Put the smallest characters at the smallest indices.
        result = list(s)
        for indices in groups.values():
            indices.sort()
            chars = sorted(s[i] for i in indices)

            for idx, char in zip(indices, chars):
                result[idx] = char

        return "".join(result)
