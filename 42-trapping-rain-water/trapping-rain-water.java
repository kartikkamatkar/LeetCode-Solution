class Solution {
    public int trap(int[] nums) {
        int l = 0;
        int w = 0;
        int r = nums.length-1;
        int lh = 0;
        int rh = 0;
        while (l < r) {
            if (nums[l] < nums[r]) {
                lh = Math.max(nums[l], lh);
                if (lh > nums[l]) {
                    w += lh - nums[l];
                 
                }
                   l++;
            } else {
                rh = Math.max(nums[r], rh);
                if (rh > nums[r]) {
                    
                    w +=rh - nums[r];
                }
                r--;

            }
        }
        return w;
    }
}