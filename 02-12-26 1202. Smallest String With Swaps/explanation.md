# 1202. Smallest String With Swaps

## Problem intuition

Allowed index pairs form an undirected graph: indices are vertices and allowed swaps are edges. Each connected component is an independent group. Characters can be rearranged freely within one component through a sequence of allowed swaps, but cannot move between components.

For each component:
1. Sort its indices in ascending order.
2. Sort the characters originally at those indices.
3. Assign the sorted characters to the sorted indices.

This places the smallest available character at the earliest possible position in each component.

## DSU (Disjoint Set Union)

DSU, also called Union-Find, identifies connected components without building an adjacency list.

- `parent[i]` stores the parent of index `i`; a root is its own parent.
- `size[i]` stores the component size, meaningful at the root.

### Find with path compression

```python
def find(x):
    if parent[x] != x:
        parent[x] = find(parent[x])
    return parent[x]
```

This returns the representative (root). Path compression points visited nodes directly to the root. For example, a chain `4 -> 3 -> 0` becomes a direct connection from 4 to 0 after `find(4)`.

### Union by size

`union(a, b)` finds both roots. If they differ, it attaches the smaller component's root below the larger component's root and updates the larger root's size. This keeps trees shallow.

## Algorithm

1. Initialize each index as its own parent; set every size to 1.
2. Process every allowed pair with `union(a, b)`.
3. Call `find(i)` for every index and group indices by their final representative.
4. For each group, sort indices and their corresponding original characters.
5. Place sorted characters at sorted indices and join the result.

DSU identifies which positions can exchange characters; sorting determines their lexicographically smallest arrangement. These are separate tasks.

## Worked example

```python
s = "gfedc"
pairs = [[0, 1], [1, 2], [3, 4]]
```

Components:
- Indices `[0, 1, 2]`: characters `g, f, e` become `e, f, g`.
- Indices `[3, 4]`: characters `d, c` become `c, d`.

```text
Original: g f e d c
Result:   e f g c d
```

Output: `"efgcd"`.

## Non-technical real-world analogy

Imagine students at a college fest divided into friendship groups. Students can exchange name badges with anyone in their connected friendship group, even if several exchanges are needed to reach one another. They cannot exchange badges with students in another group.

Identify each connected group, sort the students' positions by original order, sort their badges alphabetically, and give the smallest badge to the earliest-positioned student. DSU identifies the groups; sorting arranges the badges.

## Complexity

Let V be the number of string indices, E the number of allowed pairs, and alpha(V) the inverse Ackermann function.

- DSU initialization: O(V)
- Pair unions: O(E alpha(V))
- Grouping indices: O(V alpha(V))
- Sorting all component indices and characters: O(V log V)

**Total time:** O((V + E) alpha(V) + V log V).

**Auxiliary space:** O(V) for parent, size, component groups, and result. No adjacency list or BFS queue is required.

## BFS vs DSU

| Feature | BFS | DSU |
|---|---|---|
| Main idea | Traverse neighbours | Merge sets |
| Main structures | Adjacency list, visited array, queue | Parent and size arrays |
| Component-finding time | O(V + E) | O((V + E) alpha(V)) |
| Auxiliary space | O(V + E) | O(V) |

Both approaches find the same components and then use the same sorting strategy.

## Key takeaways

- A connected component represents indices whose characters can be rearranged among themselves.
- `find` returns a component representative; `union` merges components.
- Path compression shortens parent chains.
- Union by size keeps trees shallow.
- Call `find(i)` for the final representative. `parent[i]` may only be an intermediate parent.
- Sorting component characters and assigning them to sorted indices gives the smallest possible string.
