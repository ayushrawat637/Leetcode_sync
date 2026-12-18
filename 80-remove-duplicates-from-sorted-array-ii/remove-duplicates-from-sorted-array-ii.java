class Solution {
    public int removeDuplicates(int[] nums) {
        int i=0; int j=0;
        int n = nums.length;
        while(j+1 < n){
            if(nums[j] == nums[j+1]){
                nums[i+1] = nums[j+1];
                i++;
                j++;
            }
            while((j+1 < n) && (nums[j] == nums[j+1])){
                j++;
            }
            if(j+1 < n){
                nums[i+1] = nums[j+1];
                i++;
                j++;
            }
        }
        return i+1;
    }
}