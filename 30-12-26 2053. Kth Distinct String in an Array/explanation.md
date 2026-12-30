# 2053. Kth Distinct String in an Array

**Difficulty:** Easy  
**Date:** 30-12-2026  
**Problem:** [LeetCode 2053 - Kth Distinct String in an Array](https://leetcode.com/problems/kth-distinct-string-in-an-array/)

## 1. Problem Understanding

Given an array of strings and an integer k, return the kth string that appears exactly once in the array. The order of distinct strings must be the same as their order in the original array.

If fewer than k distinct strings exist, return an empty string.

## 2. Basic Idea: Frequency HashMap

We need two things:
- Know how many times each string occurs.
- Preserve the original array order when identifying the kth distinct string.

A frequency HashMap handles the first requirement, while a second traversal of the original array handles the second.

### Step 1: Count frequencies

Traverse the array and update each string's frequency:
- If the string is new, insert it with frequency 1.
- Otherwise, increment its existing frequency.

### Step 2: Find the kth distinct string

Traverse the original array again:
- If a string's frequency is exactly 1, it is distinct.
- Decrement k for every distinct string encountered.
- When k becomes 0, return the current string.

If the traversal finishes first, return an empty string.

**Important:** We traverse the original array in the second pass instead of iterating over the HashMap. This preserves the required input order.

## 3. Approaches and Disadvantages

### Approach 1: Brute Force

For every string, scan the array to count its occurrences. If its frequency is exactly 1, count it as a distinct string and return it when it is the kth one.

- **Time:** O(n²) in the worst case.
- **Space:** O(1) auxiliary space.
- **Disadvantage:** Repeatedly scans the array to count frequencies.

### Approach 2: Frequency HashMap + Second Traversal (Optimal)

Count every string once using a HashMap, then traverse the original array to locate the kth string whose frequency is 1.

- **Time:** O(n) average.
- **Space:** O(n).
- **Advantage:** Each string's frequency is calculated once, and original order is preserved without creating another list.

## 4. Optimal Solutions

### Python 3

~~~python
class Solution:
    def kthDistinct(self, arr: List[str], k: int) -> str:
        freq = {}

        for s in arr:
            freq[s] = freq.get(s, 0) + 1

        for s in arr:
            if freq[s] == 1:
                k -= 1
                if k == 0:
                    return s

        return ""
~~~

### Java

~~~java
class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> freq = new HashMap<>();

        for (String s : arr) {
            freq.put(s, freq.getOrDefault(s, 0) + 1);
        }

        for (String s : arr) {
            if (freq.get(s) == 1) {
                k--;
                if (k == 0) {
                    return s;
                }
            }
        }

        return "";
    }
}
~~~

### Rust

~~~rust
use std::collections::HashMap;

impl Solution {
    pub fn kth_distinct(arr: Vec<String>, k: i32) -> String {
        let mut freq: HashMap<&str, usize> = HashMap::new();

        for s in &arr {
            *freq.entry(s.as_str()).or_insert(0) += 1;
        }

        let mut remaining = k;

        for s in &arr {
            if freq[s.as_str()] == 1 {
                remaining -= 1;

                if remaining == 0 {
                    return s.clone();
                }
            }
        }

        String::new()
    }
}
~~~

## 5. Example Walkthrough

**Input:**

~~~text
arr = ["d", "b", "c", "b", "c", "a"]
k = 2
~~~

After the first traversal, the frequency map is:

| String | Frequency |
|---|---:|
| d | 1 |
| b | 2 |
| c | 2 |
| a | 1 |

Now traverse the original array:

| String | Frequency | Action | Remaining k |
|---|---:|---|---:|
| d | 1 | First distinct string | 1 |
| b | 2 | Skip | 1 |
| c | 2 | Skip | 1 |
| b | 2 | Skip | 1 |
| c | 2 | Skip | 1 |
| a | 1 | Second distinct string — return | 0 |

**Output:** "a"

## 6. Complexity Analysis

Let n be the number of strings in the array.

| Operation | Complexity |
|---|---|
| Build frequency HashMap | O(n) average |
| Second traversal | O(n) |
| Total time | **O(n) average** |
| HashMap storage | **O(n)** |
| Total auxiliary space | **O(n)** |

HashMap insertion and lookup are O(1) on average. The overall expected time complexity is O(n).

## 7. Final Takeaways

- Use a frequency HashMap when a problem requires counting occurrences.
- A frequency of exactly 1 identifies a distinct string.
- When original order matters, traverse the original array rather than relying on HashMap iteration order.
- Decrementing k while scanning avoids the need to build a separate list of distinct strings.

**Core pattern:** Frequency counting + order-preserving second traversal.
