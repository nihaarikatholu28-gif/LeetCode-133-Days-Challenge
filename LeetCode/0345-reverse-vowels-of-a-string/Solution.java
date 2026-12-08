class Solution {
    public String reverseVowels(String s) {
        String ss = "aeiouAEIOU";
        int l = 0;
        int r = s.length()-1;
        char[] arr = s.toCharArray();
        while(l<r){
            if((ss.indexOf(arr[l]) != -1) && (ss.indexOf(arr[r]) != -1)){
                char temp = arr[l];
                arr[l] = arr[r];
                arr[r] = temp;
                l++;
                r--;
            }
            else if(ss.indexOf(arr[l]) == -1){
                l++;
            }
            else if(ss.indexOf(arr[r]) == -1){
                r--;
            }
        }
        return new String(arr);
    }
}