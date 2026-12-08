class Solution {
    public String reverseWords(String s) {
        char[] arr = s.toCharArray();
        int start = 0;

        for(int i = 0; i <= s.length(); i++) {

            if(i == s.length() || s.charAt(i) == ' ') {

                int end = i - 1;

                while(start < end) {
                char temp = arr[start];
                arr[start] = arr[end];
                arr[end] = temp;

                    start++;
                    end--;
                }

                start = i+1;
            }
        }

        return new String(arr);
    }
}