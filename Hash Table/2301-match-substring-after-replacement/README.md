
# 2301. Match Substring After Replacement

**Difficulty:** Hard

## Problem Statement

Given two strings `s` and `sub`, along with character replacement mappings, determine whether `sub` can be transformed into a substring of `s`.

Each mapping `[old, new]` allows replacing a character `old` in `sub` with `new`. Each character in `sub` can be replaced at most once.

Return `true` if a valid substring match is possible; otherwise, return `false`.

## Intuition & Approach

Use a HashMap of HashSets to store the allowed replacement characters for each character in `sub`.

Instead of modifying `sub`, check every possible starting position in `s` and compare the corresponding characters.

For each character:
- If both characters are equal, the match is valid at that position.
- Otherwise, check whether the character from `s` is an allowed replacement for the corresponding character in `sub`.
- If neither condition holds, stop checking the current starting position.

If every character matches for any starting position, return `true`. Otherwise, return `false`.

## Strategy

1. Create a `HashMap<Character, Set<Character>>` to store replacement mappings.
2. Traverse the mappings and group allowed replacement characters using `computeIfAbsent()`.
3. Check every possible starting position in `s` where `sub` can fit.
4. Compare corresponding characters of both strings.
5. If characters differ, check whether the replacement is allowed.
6. If all characters match at any starting position, return `true`.
7. Return `false` if no valid substring is found.

## Complexity Analysis

Let `n` be the length of `s`, `m` be the length of `sub`, and `r` be the number of mappings.

- **Time Complexity:** O(r + (n - m + 1) × m) — Building the mapping takes O(r), and checking all possible substring positions takes O((n - m + 1) × m) expected time.
- **Space Complexity:** O(r) — The HashMap and HashSets store the replacement mappings.

## Java Solution

```java
class Solution {

    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        Map<Character, Set<Character>> mapping = new HashMap<>();
        for (char[] p : mappings) {
            mapping.computeIfAbsent(p[0], c -> new HashSet<>()).add(p[1]);
        }
        for (int i = 0; i < n - m + 1; i++) {
            for (int j = 0; j < m; j++) {
                if (
                    s.charAt(i + j) != sub.charAt(j) &&
                    (!mapping.containsKey(sub.charAt(j)) ||
                        !mapping.get(sub.charAt(j)).contains(s.charAt(i + j)))
                ) {
                    break;
                }
                if (j == m - 1) {
                    return true;
                }
            }
        }
        return false;
    }
}
```

## Key Takeaway

Preprocessing replacement rules into a HashMap of HashSets allows efficient character-level validation while checking possible substring matches.
