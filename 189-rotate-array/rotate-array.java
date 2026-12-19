class Solution {
    public void rotate(int[] nums, int k) {
         int n = nums.length;
         k %= n;
         if(k == 0){
            return ;
         }
         reverse(nums, 0 , n - k-1);
         reverse(nums , n- k , n-1);
         reverse(nums, 0 ,n-1);
    }
    private int [] reverse(int nums[] , int l , int r){
        while(l< r){
            int temp = nums[r];
            nums[r] = nums[l];
            nums[l] = temp;
            l++;
            r--;
        }
        return nums;
    }
}