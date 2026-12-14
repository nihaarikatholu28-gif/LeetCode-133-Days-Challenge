class Solution {
    public boolean checkInclusion(String s1, String s2) {

        if(s1.length() > s2.length()) {
            return false;
        }

        int[] freq1 = new int[26];
        int[] freq2 = new int[26];

        int window = s1.length();

        for(char ch : s1.toCharArray()) {
            freq1[ch - 'a']++;
        }

        for(int i = 0; i < window; i++) {
            freq2[s2.charAt(i) - 'a']++;
        }

        if(Arrays.equals(freq1, freq2)) {
            return true;
        }

        int left = 0;

        for(int right = window; right < s2.length(); right++) {

            freq2[s2.charAt(left) - 'a']--;
            freq2[s2.charAt(right) - 'a']++;

            left++;

            if(Arrays.equals(freq1, freq2)) {
                return true;
            }
        }

        return false;
    }
}