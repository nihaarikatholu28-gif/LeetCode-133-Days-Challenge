class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int left = 0;
        int sum = 0;
        double max = Double.NEGATIVE_INFINITY;
        double avg = Double.NEGATIVE_INFINITY;
        for(int right = 0;right<nums.length;right++){
            sum += nums[right];
            while((right-left+1)>=k){
                avg = (double)sum/k;
                sum -= nums[left];
                left++;
            }
            max = (double)Math.max(max,avg);
        }
        return max;
    }
}