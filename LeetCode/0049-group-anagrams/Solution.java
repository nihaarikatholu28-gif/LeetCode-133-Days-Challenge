import java.util.*;

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String, List<String>> map = new HashMap<>();

        for (int i = 0; i < strs.length; i++) {

            // Step 1: Create frequency array
            int[] freq = new int[26];

            // Step 2: Count character frequencies
            for (char ch : strs[i].toCharArray()) {
                freq[ch - 'a']++;
            }

            // Step 3: Generate frequency key
            StringBuilder frequencyKey = new StringBuilder();

            for (int count : freq) {
                frequencyKey.append(count).append("#");
            }

            String key = frequencyKey.toString();

            // Step 4: Group anagrams
            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(strs[i]);
        }

        // Step 5: Return grouped anagrams
        return new ArrayList<>(map.values());
    }
}
