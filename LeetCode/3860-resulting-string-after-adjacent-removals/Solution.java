class Solution {
    public String resultingString(String s) {
        StringBuilder ss = new StringBuilder();

        int l = 0;

        for (int r = 0; r < s.length(); r++) {
            char ch = s.charAt(r);

            if (ss.length() > 0) {
                l = ss.length() - 1;

                int value = Math.abs(ss.charAt(l) - ch);

                if (value == 1 || value == 25) {
                    ss.deleteCharAt(l);
                    continue;
                }
            }

            ss.append(ch);
        }

        return ss.toString();
    }
}