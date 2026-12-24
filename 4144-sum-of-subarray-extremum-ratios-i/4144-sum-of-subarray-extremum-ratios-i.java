class Solution {
    public double extremumRatioSum(int[] nums) {
        double ans = 0;
       for(int i = 0;i<nums.length;i++){
           double max = nums[i];
           double min = nums[i];
           for(int j = i;j<nums.length;j++){
               max = Math.max(max,nums[j]);
               min = Math.min(min,nums[j]);
               ans += (max/min);
           }
       }
        return ans;
    }
}