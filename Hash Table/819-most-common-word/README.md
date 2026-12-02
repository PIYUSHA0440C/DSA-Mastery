
# 819. Most Common Word (Easy)

## Problem Statement

Given a paragraph and an array of banned words, return the most frequently occurring word that is not banned.

The comparison must be case-insensitive, punctuation should be ignored, and the returned word must be in lowercase.

It is guaranteed that at least one non-banned word exists and that the answer is unique.

## Intuition & Approach

The solution uses string processing along with a HashSet and HashMap.

First, convert the paragraph to lowercase and split it using the regular expression `\\W+`. This separates words using non-word characters, effectively handling spaces and punctuation.

Use a HashSet to store the banned words so that checking whether a word is banned takes O(1) average time.

Then, traverse the extracted words:
- Skip empty words and banned words.
- Maintain the frequency of each valid word using a HashMap.
- Update the maximum frequency and result whenever a word's count exceeds the current maximum.

Finally, return the most frequent non-banned word.

## Strategy

1. Convert the banned array into a HashSet for efficient lookups.
2. Initialize a HashMap to store word frequencies.
3. Convert the paragraph to lowercase and split it using `\\W+`.
4. Traverse the extracted words.
5. Skip empty words and words present in the banned set.
6. Update the frequency of each valid word in the HashMap.
7. Track the word with the highest frequency.
8. Return the result.

## Complexity Analysis

- **Time Complexity:** O(n + b) — Processing and splitting the paragraph takes O(n), while building the banned set takes O(b). Each extracted word is processed once using average O(1) HashSet and HashMap operations.
- **Space Complexity:** O(n + b) — The extracted words, frequency map, and banned set require additional space.

Here, `n` is the paragraph length and `b` is the total length of all banned words.

## Java Solution

```java
class Solution {
    public String mostCommonWord(String paragraph, String[] banned) {
        HashSet<String> bannedSet = new HashSet<>(Arrays.asList(banned));
        Map<String, Integer> wordCount = new HashMap<>();

        String[] words = paragraph.toLowerCase().split("\\W+");
        String result = "";
        int maxCount = 0;

        for (String word: words) {
            if (word.isEmpty() || bannedSet.contains(word)) continue;
            int count = wordCount.getOrDefault(word, 0) + 1;
            
            wordCount.put(word, count);

            if (count > maxCount) {
                maxCount = count;
                result = word;
            }
        }

        return result;
    }
}
```

## Key Takeaway

Combining a HashSet for exclusions with a HashMap for frequency counting is an effective approach for word-frequency problems involving filtering and counting.
