# Reusable Learning Prompt — 3561. Resulting String After Adjacent Removals

Use this prompt to study the problem from first principles, with emphasis on reasoning rather than memorizing code.

---

Act as a patient Data Structures and Algorithms tutor. Teach **LeetCode 3561 — Resulting String After Adjacent Removals**.

## Teaching requirements

1. Explain the problem in plain, everyday language before using technical terminology.
2. Clarify what “leftmost adjacent pair” means and why the alphabet being circular makes `a` and `z` consecutive.
3. Explain the character-to-number mapping from 0 to 25 and derive why the valid absolute differences are 1 and 25.
4. Start with a straightforward simulation:
   - Describe how repeatedly scanning and removing pairs would work.
   - Explain why repeated scanning/removal can become O(n²).
5. Introduce the stack solution gradually:
   - Explain what the stack stores at every point.
   - Explain why the current character only needs to be compared with the stack top.
   - Explain why a successful removal requires popping the top and not pushing the current character.
   - Explain how the newly exposed stack top handles pairs created by earlier removals.
6. Perform a complete dry run for `"adcb"`, showing the stack after every character.
7. Include a separate circular-boundary example involving `z` and `a`.
8. Explain correctness using the invariant that the stack is the fully reduced result of the prefix processed so far.
9. Analyze time and auxiliary-space complexity, accounting for the fact that every character is pushed and popped at most once.
10. Present clean solutions in Python, Java, and Rust. Explain language-specific syntax that a beginner may not know.
11. Discuss edge cases:
    - A one-character string.
    - A string where no pair can be removed.
    - A string where every character is removed.
    - A pair involving `a` and `z`.
    - A removal that exposes another removable pair.

## Learning style

- Use simple, non-technical, real-life analogies where useful.
- Do not skip the reasoning between the brute-force idea and the optimal approach.
- Do not introduce advanced language features without explaining them.
- Clearly distinguish the original input's neighboring characters from characters that become neighbors after removals.
- End with a short interview-ready explanation of the algorithm.

## Code quality

Use the standard LeetCode method signatures. Keep the implementation O(n) time and O(n) auxiliary space. Avoid unnecessary libraries and clever shortcuts that hide the stack operations.
