# Practical 1

**Student:** Ananya Rajgaria  
**Course:** CSC 301 — Algorithm Design and Analysis (Fall 2025)  
**Due:** October 29, 2025

## Problem 1 — PatternFinder (DFA String Matching)

**Pattern searched:** `TAATA`  
The DFA transitions through states 0→1→2→3→4→5 on input T-A-A-T-A. State 5 is the accept state; match start = `position - 4`.

**Text used in main():** `AGTAATACTATAGGTAATAATA`  
**Matches found at indices:** `[2, 14, 17]`

**Symbol-to-symbol comparisons:**
- PatternFinder (DFA): **33**  
  Each character tests `== 'A'` first (1 comparison if A, else checks `== 'T'` for 2 total). A:11×1 + T:7×2 + other:4×2 = 33.
- Naïve algorithm: **36**

## Problem 2 — Recurrence Relations (IsSorted)

See PDF submitted to Canvas for full derivations.

## Problem 3 — Edit Distance (2-row space optimization)

Original code used an `(m+1)×(n+1)` table. This version uses only `2×(n+1)` by rotating two rows (`prev` and `curr`).

**Time:** O(m·n) — unchanged  
**Space:** O(n) — down from O(m·n)

## Files

| File | Description |
|------|-------------|
| `PatternFinder.java` | DFA-based pattern search (Problem 1) |
| `EditDistance.java` | 2-row space-optimized edit distance (Problem 3) |

## Build & Run

```bash
javac PatternFinder.java && java PatternFinder
javac EditDistance.java  && java EditDistance
```
