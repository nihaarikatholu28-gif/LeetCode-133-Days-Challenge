class Solution {
    public int pivotIndex(int[] nums) {
        
        for(int i=0;i<nums.length;i++){
            int ls = 0;
            int rs = 0;
            for(int l = i-1;l>=0;l--){
                ls += nums[l];
            }
            for(int r = i+1;r<nums.length;r++){
                rs += nums[r];
            }
            if(ls == rs){
                return i;
            }
        }
        return -1;
    }
}