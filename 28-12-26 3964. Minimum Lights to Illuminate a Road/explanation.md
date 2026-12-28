# 3964. Minimum Lights to Illuminate a Road

**Difficulty:** Medium  
**Date:** 28-12-2026  
**Problem:** [LeetCode 3964 - Minimum Lights to Illuminate a Road](https://leetcode.com/problems/minimum-lights-to-illuminate-a-road/)

## 1. Problem Understanding

We are given an array `lights` of length `n`, representing positions `0` through `n - 1` on a road.

- If `lights[i] = v` and `v > 0`, an existing bulb at position `i` illuminates the interval `[max(0, i - v), min(n - 1, i + v)]`.
- If `lights[i] = 0`, there is no existing bulb at that position.
- We may install additional bulbs. A newly installed bulb at position `j` illuminates `[max(0, j - 1), min(n - 1, j + 1)]`.

The task is to return the minimum number of additional bulbs needed to illuminate every position.

**Constraint:** `1 <= n <= 10^5`, and `0 <= lights[i] <= n`.

## 2. Key Observations

### Observation 1: Existing bulbs are range updates

An existing bulb at index `i` with radius `v` covers a continuous interval. Updating every position in that interval individually would be wasteful.

A difference array lets us record an interval in O(1):

- Increment the left boundary.
- Decrement just after the right boundary.

For the half-open interval `[l, r)`, perform:

```python
diff[l] += 1
diff[r] -= 1
```

A prefix sum then tells us how many existing bulbs illuminate each position.

### Observation 2: Only maximal dark segments need additional bulbs

After calculating existing coverage, consider each maximal consecutive segment of positions that are not illuminated.

A newly installed bulb illuminates at most three consecutive positions. Therefore, a dark segment of length `k` requires at least:

```
ceil(k / 3) = (k + 2) // 3
```

We can achieve this bound by covering the segment in groups of up to three consecutive positions. Thus, this is also sufficient.

Different maximal dark segments can be handled independently: any existing illuminated region separating two dark segments is internal to the road and spans at least three positions, while a new bulb covers at most three positions. A new bulb cannot contribute to both separated dark segments.

## 3. Approaches

### Approach 1: Brute Force Coverage

For every existing bulb, visit every position in its illumination interval and mark it as lit. Then scan the road, identify each maximal dark segment, and add `(k + 2) // 3` for a segment of length `k`.

- **Time:** O(n²) in the worst case, because many bulbs may each cover O(n) positions.
- **Space:** O(n) for the coverage array.
- **Disadvantage:** Repeatedly visits positions that may already have been marked by other bulbs.

### Approach 2: Difference Array + Prefix Sum + Greedy (Optimal)

1. Create a difference array of size `n + 1`.
2. For each existing bulb, calculate its clamped illumination interval:
   - `left = max(0, i - v)`
   - `rightExclusive = min(n, i + v + 1)`
3. Record the interval using `diff[left] += 1` and `diff[rightExclusive] -= 1`.
4. Add a sentinel using `diff[n] += 1`. This guarantees that a trailing dark segment is processed inside the same loop.
5. Compute the prefix sum. If coverage is positive, the current position is lit; otherwise, extend the current dark segment.
6. Whenever a lit position is reached, add `(segmentLength + 2) // 3` to the answer and reset the segment length.

**Complexity**
- **Time:** O(n) — one pass to record all intervals and one pass to calculate coverage and the answer.
- **Space:** O(n) — the difference array.

This is asymptotically optimal because every input element must be examined at least once.

## 4. Optimal Solutions

### Python 3

```python
class Solution:
    def minLights(self, lights: list[int]) -> int:
        n = len(lights)
        diff = [0] * (n + 1)

        for i, v in enumerate(lights):
            if v > 0:
                diff[max(0, i - v)] += 1
                diff[min(n, i + v + 1)] -= 1

        diff[n] += 1

        is_lit = 0
        seg_len = 0
        ans = 0

        for d in diff:
            is_lit += d

            if is_lit > 0:
                ans += (seg_len + 2) // 3
                seg_len = 0
            else:
                seg_len += 1

        return ans
```

### Java

```java
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                diff[Math.max(0, i - v)]++;
                diff[Math.min(n, i + v + 1)]--;
            }
        }

        diff[n]++;

        int isLit = 0;
        int segLen = 0;
        int ans = 0;

        for (int d : diff) {
            isLit += d;

            if (isLit > 0) {
                ans += (segLen + 2) / 3;
                segLen = 0;
            } else {
                segLen++;
            }
        }

        return ans;
    }
}
```

### Rust

```rust
impl Solution {
    pub fn min_lights(lights: Vec<i32>) -> i32 {
        let n = lights.len();
        let mut diff = vec![0_i32; n + 1];

        for (i, &v) in lights.iter().enumerate() {
            if v > 0 {
                let left = 0.max(i as i32 - v) as usize;
                let right = n.min(i + v as usize + 1);

                diff[left] += 1;
                diff[right] -= 1;
            }
        }

        diff[n] += 1;

        let mut is_lit = 0_i32;
        let mut seg_len = 0_i32;
        let mut ans = 0_i32;

        for d in diff {
            is_lit += d;

            if is_lit > 0 {
                ans += (seg_len + 2) / 3;
                seg_len = 0;
            } else {
                seg_len += 1;
            }
        }

        ans
    }
}
```

## 5. Example Walkthrough

### Example 1

```text
lights = [0, 0, 0, 0]
```

There are no existing bulbs, so the entire road is one dark segment of length 4.

```
additional bulbs = (4 + 2) // 3 = 2
```

One valid placement is at positions 1 and 3.

**Output:** `2`

### Example 2

```text
lights = [0, 0, 0, 2, 0]
```

The existing bulb at index 3 illuminates indices 1 through 4. Only index 0 remains dark.

```
additional bulbs = (1 + 2) // 3 = 1
```

**Output:** `1`

## 6. Important Concepts

- **Difference Array:** Efficiently records multiple range increments.
- **Prefix Sum:** Converts difference-array updates into actual coverage counts.
- **Greedy:** A dark segment of length `k` needs exactly `ceil(k / 3)` additional bulbs.
- **Sentinel:** The extra update at `diff[n]` processes a trailing dark segment without a separate cleanup statement.

## 7. Final Complexity

| Complexity | Value |
|---|---|
| Time | O(n) |
| Auxiliary Space | O(n) |

The Difference Array + Prefix Sum + Greedy solution is optimal in time complexity.
