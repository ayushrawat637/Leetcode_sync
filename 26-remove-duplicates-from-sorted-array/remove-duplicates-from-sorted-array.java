class Solution {
    public int removeDuplicates(int[] nums) {
        int i=0;
        int j=0;
        while(j+1 < nums.length) {
        while((j+1 < nums.length) && (nums[j] == nums[j+1])) {
                j++;
            }
            if(j+1 < nums.length) {
            nums[i+1] = nums[j+1];
            i++;
            j++;
            }
        }
        return (i+1);
    }
}