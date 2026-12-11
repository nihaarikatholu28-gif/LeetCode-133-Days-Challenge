class Solution {
    public String sortString(String s) {
        int[] freq = new int[26];

        // Count frequency of each character
        for(int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        StringBuilder result = new StringBuilder();

        while(result.length() < s.length()) {

            // Forward traversal: a to z
            for(int i = 0; i < 26; i++) {
                if(freq[i] > 0) {
                    result.append((char)(i + 'a'));
                    freq[i]--;
                }
            }

            // Backward traversal: z to a
            for(int i = 25; i >= 0; i--) {
                if(freq[i] > 0) {
                    result.append((char)(i + 'a'));
                    freq[i]--;
                }
            }
        }

        return result.toString();
    }
}