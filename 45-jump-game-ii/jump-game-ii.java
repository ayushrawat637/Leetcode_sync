class Solution {
    public int jump(int[] nums) {
        if(nums.length==1)  return 0;
        int n = nums.length;
        int End = 0;
        int maxReach = 0;
        int count = 0;
        for(int i=0; i<nums.length; i++) {
            maxReach = Math.max(maxReach, i+nums[i]);
            if(i == End) {
                count++;
                End = maxReach;
            }
            if(End >= n-1)  break;
        }
        return count;
    }
}