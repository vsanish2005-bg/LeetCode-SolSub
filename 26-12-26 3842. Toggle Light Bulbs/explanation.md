# 3842. Toggle Light Bulbs

**Difficulty:** Easy  
**Date:** 26-12-2026  
**Problem:** [LeetCode 3842 - Toggle Light Bulbs](https://leetcode.com/problems/toggle-light-bulbs/)

## 1. Problem Understanding

There are 100 bulbs numbered from 1 to 100, and all bulbs are initially OFF.

For every value in the input array `bulbs`:
- If that bulb is OFF, turn it ON.
- If that bulb is ON, turn it OFF.

Return the numbers of all bulbs that remain ON, in ascending order.

## 2. Key Observation

Every occurrence of a bulb number toggles its state.

Therefore:
- An even number of occurrences leaves the bulb OFF.
- An odd number of occurrences leaves the bulb ON.

We can represent the two states using bits:

| State | Meaning |
|---|---|
| 0 | OFF |
| 1 | ON |

XOR with 1 flips a bit:

- `0 ^ 1 = 1`
- `1 ^ 1 = 0`

Since bulb numbers are limited to the range 1–100, we can use a fixed-size array and use each bulb number directly as an index.

## 3. Approaches

### Approach 1: Direct Simulation with a Boolean/Integer Array (Optimal)

Create an array of size 101. Index 0 is unused, and every other index represents a bulb.

Initially, every entry is 0 (OFF).

For each bulb in the input:

```python
state[bulb] ^= 1
```

After processing all operations, traverse indices 1 through 100. Append every index whose state is 1.

Because we traverse in ascending order, the result is already sorted. No separate sorting step is required.

**Complexity analysis**

Let:
- `n` = number of input operations.
- `M` = maximum bulb number (100).

| Operation | Complexity |
|---|---:|
| Initialize state array | O(M) |
| Process all bulbs | O(n) |
| Collect bulbs that are ON | O(M) |

- **Time:** O(n + M), which is O(n) because M = 100 is fixed.
- **Auxiliary space:** O(M) = O(1), excluding the output list.

**Why this is optimal here:** The value range is small and fixed, so direct addressing avoids hashing and sorting overhead.

### Approach 2: HashSet (Insert/Remove)

Maintain a set containing only bulbs that are currently ON.

For every bulb:
- If it is already in the set, remove it.
- Otherwise, add it.

At the end, sort the remaining set.

- **Average time:** O(n + k log k), where k is the number of bulbs left ON.
- **Auxiliary space:** O(k).
- **Disadvantage:** Sorting is necessary, and hashing is unnecessary overhead when the value range is only 1–100.

### Approach 3: HashMap Frequency Counting

Count how many times each bulb appears.

A bulb remains ON if its frequency is odd; otherwise, it remains OFF. Collect the keys with odd frequencies and sort them.

- **Average time:** O(n + k log k).
- **Auxiliary space:** O(k), where k is the number of distinct bulb numbers.
- **Disadvantage:** We only need the parity of each frequency, so storing complete counts is more information than necessary.

## 4. Optimal Python Solution

```python
class Solution:
    def toggleLightBulbs(self, bulbs: List[int]) -> List[int]:
        state = [0] * 101

        for bulb in bulbs:
            state[bulb] ^= 1

        result = []
        for bulb in range(1, 101):
            if state[bulb] == 1:
                result.append(bulb)

        return result
```

## 5. Important Concepts

### XOR as a Toggle Operation

XOR with 1 flips a binary state. Applying it an even number of times restores the original state; applying it an odd number of times flips the state.

### Direct Addressing

When values come from a small, known range, an array can represent them directly through their indices. This can replace a HashMap or HashSet.

### Naturally Sorted Output

Iterating through the state array from index 1 to 100 automatically produces the answer in ascending order.

## 6. Final Takeaway

The key is to use the constraints. A HashSet or HashMap is perfectly valid, but the fixed range of bulb numbers makes a static array with XOR simpler and more efficient.

**Final complexity:** O(n) time and O(1) auxiliary space, since the state array always has 101 entries.
