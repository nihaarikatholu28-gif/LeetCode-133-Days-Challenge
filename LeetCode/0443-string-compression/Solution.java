class Solution {
    public int compress(char[] chars) {
        
        StringBuilder s = new StringBuilder();
            int start = 0;
            while(start < chars.length){
                 
                int count = 0;
                int i = start;
                
                while(i < chars.length && chars[start] == chars[i]){
                    count++;
                    i++;
                }
                s.append(chars[start]);
                if(count > 1){
                    s.append(count);
                }
            
                start = i;
            }
        for(int i=0;i<s.length();i++){
            chars[i] = s.charAt(i);
        }
        return s.length();
    }
}