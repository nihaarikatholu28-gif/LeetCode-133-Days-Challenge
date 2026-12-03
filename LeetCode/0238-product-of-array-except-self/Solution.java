class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] answer = new int[nums.length];
        int pp = 1;
        
        for(int i=0;i<nums.length;i++){
            answer[i] = pp;
            pp = pp*nums[i];
        }
        int sp = 1;
        for(int i=nums.length-1;i>=0;i--){
            answer[i] = answer[i]*sp;
            sp = sp*nums[i];
        }
        return answer;
    }
}