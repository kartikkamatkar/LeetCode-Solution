class Solution {
    public int[] replaceElements(int[] nums) {
       int max = -1 ;
       int n = nums.length-1;
       for(int i = n ;i >= 0 ;i--){
        int curr = nums[i];
        nums[i] = max;
        max = Math.max(max, curr);
       }
       return nums;
    }
}