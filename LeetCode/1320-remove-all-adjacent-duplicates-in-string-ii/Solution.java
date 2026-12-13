class Solution {
    public String removeDuplicates(String s, int k) {
        StringBuilder sb = new StringBuilder();
        int[] count = new int[s.length()];
        for(char ch:s.toCharArray()){
            if(sb.length()>0 && sb.charAt(sb.length()-1) == ch){
                
                sb.append(ch);
                count[sb.length() - 1] =
                    count[sb.length() - 2] + 1;

            } else {

                sb.append(ch);
                count[sb.length() - 1] = 1;
            }

            if (count[sb.length() - 1] == k) {
                sb.delete(sb.length() - k, sb.length());
            }
        }

        return sb.toString();
    }
}