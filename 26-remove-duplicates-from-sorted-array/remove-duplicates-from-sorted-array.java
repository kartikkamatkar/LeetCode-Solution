class Solution {
    public int removeDuplicates(int[] nums) {
        // int j = 0 ;
        // int ans [] = new int[nums.length];
        // int p = 0 ;
        // for(int i = 1 ;i < nums.length ;i++){
        //     if(nums[i] == nums[j]){
        //         j++;
        //     }
        //     else if(nums[i] != nums[j]){
        //         ans[p++] = nums[i];
        //         j++;
        //     }
        // }
        // return j;

        int j = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] != nums[j]){
                nums[++j] = nums[i];
            }
        }

        return ++j;
    }
}