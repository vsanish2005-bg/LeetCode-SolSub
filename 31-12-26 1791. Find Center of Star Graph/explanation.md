# 1791. Find Center of Star Graph

**Difficulty:** Easy  
**Date:** 31-12-2026  
**Problem:** [LeetCode 1791 - Find Center of Star Graph](https://leetcode.com/problems/find-center-of-star-graph/)

## 1. Problem Understanding

Given an undirected star graph with n nodes labelled from 1 to n, return its center node.

A star graph has one center node connected to every other node. Every other node is a leaf connected only to the center.

## 2. Key Observation

Every edge in a star graph contains the center node. Therefore, any two edges must share exactly one common node, and that common node is the center.

We only need to inspect the first two edges.

Let the first two edges be [a, b] and [c, d]:

- If a == c or a == d, then a is the center.
- Otherwise, b must be the center.

There is no need to build an adjacency list, calculate degrees, or traverse the graph.

## 3. Optimal Solutions

### Java

~~~java
class Solution {
    public int findCenter(int[][] edges) {
        int a = edges[0][0];
        int b = edges[0][1];

        int c = edges[1][0];
        int d = edges[1][1];

        return (a == c || a == d) ? a : b;
    }
}
~~~

### Python 3

~~~python
class Solution:
    def findCenter(self, edges: list[list[int]]) -> int:
        a, b = edges[0]
        c, d = edges[1]

        return a if a == c or a == d else b
~~~

### Rust

~~~rust
impl Solution {
    pub fn find_center(edges: Vec<Vec<i32>>) -> i32 {
        let a = edges[0][0];
        let b = edges[0][1];

        let c = edges[1][0];
        let d = edges[1][1];

        if a == c || a == d {
            a
        } else {
            b
        }
    }
}
~~~

## 4. Example Walkthrough

**Input:**

~~~text
edges = [[1, 2], [2, 3], [4, 2]]
~~~

Inspect only the first two edges:

- First edge: [1, 2]
- Second edge: [2, 3]
- Common node: 2

**Output:** 2

## 5. Complexity Analysis

Only two edges and four endpoint values are inspected.

| Complexity | Value |
|---|---|
| Time | **O(1)** |
| Auxiliary Space | **O(1)** |

## 6. Comparison with Degree Counting

A degree-counting approach traverses all edges, stores node degrees, and searches for the node with degree n-1.

- Degree counting: O(n) time and O(n) space.
- First-two-edges observation: O(1) time and O(1) auxiliary space.

Both approaches are correct, but exploiting the star graph property gives the optimal solution.

## 7. Final Takeaways

- Every edge in a star graph contains the center.
- Any two edges share the center node.
- Inspecting only the first two edges is sufficient.
- Recognising a graph's structural property can eliminate unnecessary graph construction and traversal.

**Core pattern:** Graph property + constant-time observation.
