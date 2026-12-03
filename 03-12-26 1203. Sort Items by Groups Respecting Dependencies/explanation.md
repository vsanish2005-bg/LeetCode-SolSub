# 1203. Sort Items by Groups Respecting Dependencies

**Date:** 03-12-2026  
**Topics:** Graphs, Topological Sort, Kahn's BFS, DAGs, grouping

## 1. Problem understanding

We are given n items, m groups, group[i] (or -1 when ungrouped), and beforeItems[i], the prerequisites of item i. Return an ordering where every prerequisite appears first and all items belonging to one group are consecutive. Return an empty list if no valid ordering exists.

Every item with group -1 must receive its own unique new group.

## 2. Initial thought process and brute-force approach

A natural first thought is to collect items by group, arrange the groups, and put each group's items together. But grouping alone does not satisfy prerequisites: an item in one group may need to appear before an item in another group.

A brute-force direction is to generate permutations of all items and check whether each permutation satisfies both the prerequisite rules and group contiguity. In the worst case, this means considering up to n! permutations, which is impractical. Trying every group permutation and every internal item ordering is also combinatorial.

The important observation is that there are two levels of ordering constraints:
- Item-level: which individual item must come before another?
- Group-level: which entire group must come before another?

For example, A in G0 must precede C in G1, which implies G0 -> G1. If D in G1 must precede B in G0, that implies G1 -> G0. The item dependencies may be acyclic, but the group constraints form a cycle. No contiguous group ordering can satisfy both.

**Therefore, we need two graphs and two topological sorts.**

## 3. Item graph

Create one node per item. If u appears in beforeItems[v], then u must appear before v. Add the directed edge u -> v.

```python
item_graph[u].append(v)
item_indegree[v] += 1
```

The item graph stores every individual prerequisite.

## 4. Group graph

Create one node per group, including newly assigned groups. For each item edge u -> v:
- If group[u] == group[v], do not add a group edge. The item graph already handles this dependency.
- If the groups differ, add group[u] -> group[v].

Use a set for each group's neighbours. Multiple item dependencies can imply the same group edge, and the group graph needs that relationship only once. Increase the destination group's indegree only when a new edge is inserted.

## 5. Assign unique groups to ungrouped items

```python
for i in range(n):
    if group[i] == -1:
        group[i] = m
        m += 1
```

Each ungrouped item receives a fresh ID. Incrementing m ensures the next ungrouped item receives a different ID.

## 6. Kahn's BFS topological sort

Indegree is the number of incoming edges to a node.

1. Enqueue every node with indegree zero.
2. Pop a node and append it to the topological order.
3. Visit its outgoing neighbours and decrement their indegrees.
4. When a neighbour's indegree becomes zero, enqueue it.
5. Continue until the queue is empty.

If fewer than all nodes were processed, a cycle exists: some nodes could not reach indegree zero. The initial queue does not have to be empty for a cycle to exist; Kahn's algorithm may process some nodes and then get stuck.

```python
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
```

Run this independently on the item graph and group graph:
- An item-graph cycle means the prerequisites cannot all be satisfied.
- A group-graph cycle means the groups cannot be kept contiguous while satisfying cross-group dependencies.

Both graphs must be acyclic.

## 7. Bucket items and concatenate groups

After obtaining item_order, walk through it and append each item to its group's bucket. This preserves the relative order of items inside each group. Do not sort a bucket again.

```python
buckets = [[] for _ in range(m)]
for item in item_order:
    buckets[group[item]].append(item)
```

Then concatenate complete buckets in group_order:

```python
result = []
for g in group_order:
    result.extend(buckets[g])
```

Use extend(), not append(): extend() adds the individual items from a bucket, while append() would insert the entire bucket as a nested list.

## 8. Worked example from our session

```python
n = 5
m = 2
group = [0, 0, 1, 1, -1]
beforeItems = [
    [],
    [],
    [0],
    [1],
    [3]
]
```

Item 4 is ungrouped, so assign it a new group ID, 2:

```python
group = [0, 0, 1, 1, 2]
m = 3
```

### Item graph

The item dependencies are 0 -> 2, 1 -> 3, and 3 -> 4.

```python
item_graph = [[2], [3], [], [4], []]
item_indegree = [0, 0, 1, 1, 1]
item_order = [1, 0, 3, 2, 4]  # one valid order
```

### Group graph

- 0 -> 2 induces G0 -> G1.
- 1 -> 3 also induces G0 -> G1; this duplicate is stored only once.
- 3 -> 4 induces G1 -> G2.

```python
group_graph = [{1}, {2}, set()]
group_indegree = [0, 1, 1]
group_order = [0, 1, 2]
```

### Buckets and final result

Preserve item order while bucketing:

```python
buckets = [
    [1, 0],  # G0
    [3, 2],  # G1
    [4]      # G2
]
```

Concatenating in group order gives:

```python
result = [1, 0, 3, 2, 4]
```

This respects all prerequisites and keeps each group contiguous.

## 9. Why the approach is correct

1. **Within a group:** items are taken from the item topological order, so their relative prerequisite order is preserved.
2. **Across groups:** every cross-group dependency creates a group edge. Group topological order places the prerequisite group before the dependent group.
3. **Contiguity:** each bucket is appended as one complete block, so members of a group cannot be separated by another group.

If either graph cannot be fully topologically sorted, no valid ordering exists.

## 10. Complexity analysis

Let n be the number of items, m' the total number of groups after assigning new groups, and E the number of prerequisite edges.

- Assign groups: O(n)
- Build graphs: O(n + E) expected, including set insertions
- Both topological sorts: O(n + m' + E)
- Bucketing and concatenation: O(n + m')

**Time complexity:** O(n + m' + E) expected.  
**Space complexity:** O(n + m' + E).

## 11. Common mistakes

1. Leaving group ID -1 unchanged or assigning the same new group to multiple ungrouped items.
2. Reversing the edge: prerequisite u must create u -> v.
3. Adding same-group dependencies to the group graph.
4. Counting duplicate group edges more than once.
5. Checking only one graph for cycles.
6. Returning item_order directly, because it may interleave groups.
7. Reordering items inside buckets and breaking their prerequisite order.
8. Using append(bucket) instead of extend(bucket).

## 12. Everyday analogy: organising a college fest

Imagine a college fest with separate teams and tasks. The item graph represents task prerequisites: the sound check must wait for the stage setup. The group graph represents team-level ordering: one team's block may need to finish before another team's block begins.

A task ordering alone might interleave teams. So we check task dependencies and team dependencies separately, preserve task order within each team, and then place complete teams in a valid order.

## Final takeaway

**Two graphs, two topological sorts, then bucket and concatenate.**

The item graph handles prerequisites, the group graph handles cross-group ordering, and bucketing plus concatenation enforces group contiguity.
