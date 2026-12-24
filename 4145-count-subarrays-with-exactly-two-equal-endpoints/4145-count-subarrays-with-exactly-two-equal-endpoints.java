class Solution {
    public int countSubarrays(int[] nums) {
        int count = 0;
        Set<Integer> ans = new HashSet<>();
        for(int num : nums){
            if(ans.contains(num)) count++;
            else ans.add(num);
        }
        return count;
    }
}