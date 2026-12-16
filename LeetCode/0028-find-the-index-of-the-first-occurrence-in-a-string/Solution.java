class Solution {
    public int strStr(String haystack, String needle) {

        int window = needle.length();

        if(window > haystack.length()){
            return -1;
        }

        for(int left = 0; left <= haystack.length() - window; left++){

            if(haystack.substring(left, left + window).equals(needle)){
                return left;
            }
        }

        return -1;
    }
}