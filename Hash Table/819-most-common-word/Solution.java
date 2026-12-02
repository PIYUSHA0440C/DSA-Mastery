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
