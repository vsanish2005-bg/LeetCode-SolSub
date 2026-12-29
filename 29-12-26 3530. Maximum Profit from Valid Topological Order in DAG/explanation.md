# 3530. Maximum Profit from Valid Topological Order in DAG

**Difficulty:** Hard  
**Date:** 29-12-2026  
**Problem:** [LeetCode 3530 - Maximum Profit from Valid Topological Order in DAG](https://leetcode.com/problems/maximum-profit-from-valid-topological-order-in-dag/)

## 1. Problem Understanding

We are given a DAG with n nodes, directed edges describing dependencies, and a score for every node. We must arrange all nodes in a valid topological order. A node placed at 1-based position p contributes score[node] * p. Return the maximum possible total profit.

**Constraint:** n <= 22. This makes Bitmask Dynamic Programming feasible.

## 2. First Observation: Kahn's Algorithm

Your graph intuition is correct. Kahn's Algorithm works as follows:

1. Calculate every node's indegree.
2. Initially, nodes with indegree 0 are eligible.
3. Select an eligible node and process it.
4. Decrease the indegree of its outgoing neighbours.
5. A neighbour becomes eligible when its indegree reaches 0.

Since the graph is a DAG, at least one valid topological ordering exists.

However, ordinary Kahn's Algorithm only produces a valid ordering. It does not necessarily maximize profit.

### Why a normal queue is insufficient

Example:

- edges = [[0, 1], [0, 2]]
- score = [1, 6, 3]

Node 0 must be first. Then both nodes 1 and 2 are eligible.

- Order [0, 1, 2]: profit = 1*1 + 6*2 + 3*3 = 22
- Order [0, 2, 1]: profit = 1*1 + 3*2 + 6*3 = 25

Both orders are valid, but the second is better. We must explore the available choices and retain the best result.

## 3. Optimal Approach: Bitmask DP + Topological Ordering

Instead of explicitly maintaining a queue for every possible ordering, represent the set of already processed nodes using a bitmask.

### Step 1: Build prerequisite masks

For every node v, store all nodes that must be processed before it.

~~~python
pre = [0] * n

for u, v in edges:
    pre[v] |= (1 << u)
~~~

If bit u is set in pre[v], node u is a prerequisite of node v.

### Step 2: Define the DP state

~~~python
dp = [-1] * (1 << n)
dp[0] = 0
~~~

- A set bit in mask means that node has already been processed.
- dp[mask] is the maximum profit achievable after processing exactly those nodes.
- -1 indicates an unreachable state.
- The empty mask has profit 0.

There are 2^n possible masks.

### Step 3: Find the next eligible node

The next 1-based position is:

~~~python
position = mask.bit_count() + 1
~~~

A node i can be selected when:

1. It has not already been processed.
2. Every prerequisite of i is present in the current mask.

The second condition is:

~~~python
(pre[i] & mask) == pre[i]
~~~

This is the key connection to Kahn's Algorithm: a node is eligible precisely when all its incoming dependencies have been satisfied.

### Step 4: Transition

After selecting node i, add its contribution at the current position:

~~~python
new_mask = mask | (1 << i)

dp[new_mask] = max(
    dp[new_mask],
    dp[mask] + score[i] * position
)
~~~

Different valid orders may reach the same mask. We only need to retain the maximum profit for that mask because all future choices depend on the processed set, not on the exact order used to reach it.

The answer is dp[(1 << n) - 1], the state in which every node has been processed.

## 4. Approaches and Disadvantages

### Approach 1: Generate every valid topological ordering

Use backtracking to choose any currently eligible node, recursively explore the remaining graph, and calculate the profit for every complete ordering.

- **Time:** Up to O(n! * n) in the worst case.
- **Space:** O(n) auxiliary recursion/state space, excluding stored results.
- **Disadvantage:** The number of valid orderings can grow factorially. Repeated subproblems are recomputed.

### Approach 2: Ordinary Kahn's Algorithm

Use a queue to process indegree-zero nodes.

- **Time:** O(V + E).
- **Space:** O(V + E).
- **Disadvantage:** Produces a valid topological order, but a single queue order is not guaranteed to maximize the weighted position sum.

### Approach 3: Bitmask DP + prerequisite masks (Optimal)

Enumerate reachable processed-node sets and try every eligible next node, retaining the best profit per state.

- **Time:** O(E + n * 2^n).
- **Space:** O(2^n + n).
- **Advantage:** Avoids recomputing different orderings that reach the same processed-node set.

## 5. Optimal Solutions

### Python 3

~~~python
class Solution:
    def maxProfit(self, n: int, edges: List[List[int]], score: List[int]) -> int:
        pre = [0] * n

        for u, v in edges:
            pre[v] |= (1 << u)

        dp = [-1] * (1 << n)
        dp[0] = 0

        for mask in range(1 << n):
            if dp[mask] == -1:
                continue

            position = mask.bit_count() + 1

            for i in range(n):
                if (mask & (1 << i)) == 0 and (pre[i] & mask) == pre[i]:
                    new_mask = mask | (1 << i)

                    dp[new_mask] = max(
                        dp[new_mask],
                        dp[mask] + score[i] * position
                    )

        return dp[(1 << n) - 1]
~~~

### Java

~~~java
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];

        for (int[] edge : edges) {
            pre[edge[1]] |= (1 << edge[0]);
        }

        int totalMasks = 1 << n;
        int[] dp = new int[totalMasks];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {
            if (dp[mask] == -1) {
                continue;
            }

            int position = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) == 0 &&
                    (pre[i] & mask) == pre[i]) {

                    int newMask = mask | (1 << i);

                    dp[newMask] = Math.max(
                        dp[newMask],
                        dp[mask] + score[i] * position
                    );
                }
            }
        }

        return dp[totalMasks - 1];
    }
}
~~~

### Rust

~~~rust
impl Solution {
    pub fn max_profit(n: i32, edges: Vec<Vec<i32>>, score: Vec<i32>) -> i32 {
        let n = n as usize;
        let mut pre = vec![0_usize; n];

        for edge in edges {
            let u = edge[0] as usize;
            let v = edge[1] as usize;
            pre[v] |= 1 << u;
        }

        let total_masks = 1_usize << n;
        let mut dp = vec![-1_i32; total_masks];
        dp[0] = 0;

        for mask in 0..total_masks {
            if dp[mask] == -1 {
                continue;
            }

            let position = mask.count_ones() as i32 + 1;

            for i in 0..n {
                if (mask & (1 << i)) == 0 &&
                    (pre[i] & mask) == pre[i] {

                    let new_mask = mask | (1 << i);

                    dp[new_mask] = dp[new_mask].max(
                        dp[mask] + score[i] * position
                    );
                }
            }
        }

        dp[total_masks - 1]
    }
}
~~~

## 6. Example Walkthrough

**Input:**

~~~text
n = 3
edges = [[0, 1], [0, 2]]
score = [1, 6, 3]
~~~

Prerequisite masks:

- Node 0: 000 (no prerequisites)
- Node 1: 001 (requires node 0)
- Node 2: 001 (requires node 0)

Initially, only node 0 is eligible. After selecting node 0, nodes 1 and 2 are both eligible.

The best complete ordering is [0, 2, 1].

~~~text
Profit = 1 * 1 + 3 * 2 + 6 * 3
       = 1 + 6 + 18
       = 25
~~~

**Output:** 25

## 7. Complexity Analysis

Let n be the number of nodes and E the number of edges.

| Operation | Complexity |
|---|---|
| Build prerequisite masks | O(E) |
| Number of possible states | O(2^n) |
| Try all nodes per state | O(n) |
| Total time | **O(E + n * 2^n)** |
| DP storage | O(2^n) |
| Prerequisite masks | O(n) |
| Total space | **O(2^n + n)** |

With n <= 22, there are at most 2^22 = 4,194,304 masks.

## 8. Final Takeaways

- Kahn's Algorithm gives the eligibility rule: process a node only after all its prerequisites.
- A normal topological sort does not optimize profit when multiple valid choices exist.
- Bitmask DP represents the set of processed nodes compactly.
- The number of processed nodes determines the next 1-based position.
- Keeping only the maximum profit for each mask avoids repeating equivalent subproblems.

**Core pattern:** When a problem asks for an optimal ordering under dependency constraints and n is small (around 20–22), consider Bitmask DP over valid topological orderings.
