class Solution {
    public int[] sortedSquares(int[] nums) {
       int l = 0;
       int r = nums.length-1;
       while(l <= r){
        if(Math.abs(nums[l]) <= Math.abs(nums[r])){
            nums[l] = nums[l] * nums[l];
            l++;
        }
        else{
            nums[r] = nums[r] * nums[r];
            r--;

        }
       }
       Arrays.sort(nums);
       return nums;
    }
}