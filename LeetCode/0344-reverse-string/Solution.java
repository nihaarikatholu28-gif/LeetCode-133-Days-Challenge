class Solution {
    public void reverseString(char[] s) {
        StringBuilder sb = new StringBuilder();
        int n = s.length;
        for(int i=n-1;i>=0;i--){
            sb.append(s[i]);
        }
        for(int i=0;i<n;i++){
            s[i] = sb.charAt(i);
        }
    }
}