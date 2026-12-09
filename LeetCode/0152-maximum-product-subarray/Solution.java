class Solution {
    public int maxProduct(int[] nums) {
        int mp = Integer.MIN_VALUE;
        for(int l = 0;l<nums.length;l++){
            int p = 1;
            for(int r=l;r<nums.length;r++){
                p = p * nums[r];
                mp = Math.max(mp,p);
            }
        }
        
        return mp==Integer.MIN_VALUE ? 0 : mp;
    }
}