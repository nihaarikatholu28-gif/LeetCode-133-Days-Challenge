class Solution {
    public char findTheDifference(String s, String t) {
        HashMap<Character,Integer> smap = new HashMap<>();
        HashMap<Character,Integer> tmap = new HashMap<>();

        for(char ch1:s.toCharArray()){
            smap.put(ch1,smap.getOrDefault(ch1,0)+1);
        }
        for(char ch2:t.toCharArray()){
            tmap.put(ch2,tmap.getOrDefault(ch2,0)+1);
        }
        for(Map.Entry<Character,Integer> entry:tmap.entrySet()){
            char key = entry.getKey();
            int freq = entry.getValue();
            if(!smap.containsKey(key) || smap.get(key) < freq){
                return key;
            }
        }
        return ' ';
    }
}