class Solution {
    public String makeGood(String s) {

        StringBuilder sb = new StringBuilder();

        for (char ch : s.toCharArray()) {

            if (sb.length() > 0 &&
                Character.toLowerCase(sb.charAt(sb.length()-1)) ==
                Character.toLowerCase(ch) &&
                sb.charAt(sb.length()-1) != ch) {

                sb.deleteCharAt(sb.length()-1);

            } else {
                sb.append(ch);
            }
        }

        return sb.toString();
    }
}