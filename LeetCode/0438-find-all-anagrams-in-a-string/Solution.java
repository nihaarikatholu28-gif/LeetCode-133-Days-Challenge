class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int[] freq1 = new int[26];
        int[] freq2 = new int[26];
        List<Integer> list = new ArrayList<>();
        int window = p.length();
        
        if(window > s.length()){
            return list;
        }
        
        for(char ch:p.toCharArray()){
            freq1[ch-'a']++;
        }
        for(int i=0;i<window;i++){
            freq2[s.charAt(i)-'a']++;
        }
        if(Arrays.equals(freq1, freq2)){
            list.add(0);
        }
        int left = 0;
        for(int right=window;right<s.length();right++){
            freq2[s.charAt(left)-'a']--;
            freq2[s.charAt(right)-'a']++;
            left++;
            if(Arrays.equals(freq1,freq2)){
                list.add(left);
            }
        }
        return list;
    }
}