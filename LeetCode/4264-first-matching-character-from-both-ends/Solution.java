class Solution {
    public int firstMatchingIndex(String s) {
        for(int i = 0;i<s.length();i++){
            int r = s.length()-i-1;
            if(s.charAt(i) == s.charAt(r)){
                return i;
            }
        }
        return -1;
    }
}