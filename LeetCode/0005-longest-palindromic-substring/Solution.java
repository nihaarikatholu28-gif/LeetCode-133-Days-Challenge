
class Solution {

    public String longestPalindrome(String s) {

        String longestPalindrome = "";

        for (int l = 0; l < s.length(); l++) {

            for (int r = l; r < s.length(); r++) {

                String sub = s.substring(l, r + 1);

                if (isPalindrome(sub)) {

                    if (sub.length() > longestPalindrome.length()) {
                        longestPalindrome = sub;
                    }
                }
            }
        }

        return longestPalindrome;
    }

    public boolean isPalindrome(String str) {

        int l = 0;
        int r = str.length() - 1;

        while (l < r) {

            if (str.charAt(l) != str.charAt(r)) {
                return false;
            }

            l++;
            r--;
        }

        return true;
    }
}
