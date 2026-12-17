class Solution {
    public long maxProduct(int[] nums) {
       long first=0,second=0;
       for(int i=0; i<nums.length; i++){
        long abs = Math.abs(nums[i]);
        if(abs>first){
            second = first;
            first = abs;
        }
        else if(abs>second){
            second = abs;
        }
       }
       return first*second*100000; 
    }
}