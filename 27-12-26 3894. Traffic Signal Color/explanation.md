# 3894. Traffic Signal Color

**Difficulty:** Easy  
**Date:** 27-12-2026  
**Problem:** [LeetCode 3894 - Traffic Signal Color](https://leetcode.com/problems/traffic-signal-color/)

## 1. Problem Understanding

We are given an integer `timer`, representing the remaining time on a traffic signal. Return the corresponding signal color based on the rules:

| Condition | Result |
|---|---|
| `timer == 0` | `"Green"` |
| `timer == 30` | `"Orange"` |
| `30 < timer <= 90` | `"Red"` |
| Any other value | `"Invalid"` |

## 2. Key Observation

The answer is determined entirely by a few fixed conditions. There is no need for a loop, data structure, simulation, or additional state.

We simply check the exact values first, then the valid range, and return `"Invalid"` if none of the conditions match.

The range condition is exclusive at 30 and inclusive at 90:

- 30 is Orange, not Red.
- 31 through 90 are Red.
- Values such as 1, 29, 91, and 1000 are Invalid.

## 3. Optimal Approach: Conditional Checks

1. If `timer == 0`, return `"Green"`.
2. Else if `timer == 30`, return `"Orange"`.
3. Else if `30 < timer <= 90`, return `"Red"`.
4. Otherwise, return `"Invalid"`.

The conditions are mutually exclusive, so the order does not change the result, but checking them in the order given by the problem makes the implementation easy to follow.

## 4. Solutions

### Python 3

```python
class Solution:
    def trafficSignal(self, timer: int) -> str:
        if timer == 0:
            return "Green"
        elif timer == 30:
            return "Orange"
        elif 30 < timer <= 90:
            return "Red"
        else:
            return "Invalid"
```

### Java

```java
class Solution {
    public String trafficSignal(int timer) {
        if (timer == 0) {
            return "Green";
        } else if (timer == 30) {
            return "Orange";
        } else if (timer > 30 && timer <= 90) {
            return "Red";
        } else {
            return "Invalid";
        }
    }
}
```

### Rust

```rust
impl Solution {
    pub fn traffic_signal(timer: i32) -> String {
        if timer == 0 {
            "Green".to_string()
        } else if timer == 30 {
            "Orange".to_string()
        } else if timer > 30 && timer <= 90 {
            "Red".to_string()
        } else {
            "Invalid".to_string()
        }
    }
}
```

## 5. Example Walkthrough

**Example 1**

```text
timer = 60
```

- Not equal to 0.
- Not equal to 30.
- Satisfies `30 < 60 <= 90`.

**Output:** `"Red"`

**Example 2**

```text
timer = 5
```

- Not equal to 0.
- Not equal to 30.
- Does not satisfy `30 < 5 <= 90`.

**Output:** `"Invalid"`

## 6. Complexity Analysis

| Complexity | Value | Reason |
|---|---|---|
| Time | O(1) | A fixed number of conditional checks |
| Auxiliary Space | O(1) | No additional data structures |

## 7. Final Takeaway

This is a direct conditional-logic problem. The optimal solution is simply an if-elif-else chain using the exact thresholds supplied in the statement.

**Final complexity: O(1) time and O(1) auxiliary space.**
