import java.util.*;
class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> result = new ArrayList<>();
        if (words.length == 0) {
            return result;
        }
        int wordLen = words[0].length();
        int wordCount = words.length;
        int windowSize = wordLen * wordCount;
        if (s.length() < windowSize) {
            return result;
        }
        HashMap<String, Integer> wordMap = new HashMap<>();
        for (String word : words) {
            wordMap.put(word, wordMap.getOrDefault(word, 0) + 1);
        }
        for (int offset = 0; offset < wordLen; offset++) {
            HashMap<String, Integer> seen = new HashMap<>();
            int left = offset;
            int count = 0;
            for (int right = offset;
                 right + wordLen <= s.length();
                 right += wordLen) {
                String word = s.substring(right, right + wordLen);
                if (!wordMap.containsKey(word)) {
                    seen.clear();
                    count = 0;
                    left = right + wordLen;
                    continue;
                }
                seen.put(word, seen.getOrDefault(word, 0) + 1);
                count++;
                while (seen.get(word) > wordMap.get(word)) {
                    String leftWord =
                        s.substring(left, left + wordLen);
                    seen.put(leftWord, seen.get(leftWord) - 1);
                    left += wordLen;
                    count--;
                }
                if (count == wordCount) {
                    result.add(left);
                    String leftWord =
                        s.substring(left, left + wordLen);
                    seen.put(leftWord, seen.get(leftWord) - 1);
                    left += wordLen;
                    count--;
                }
            }
        }
        return result;
    }
}