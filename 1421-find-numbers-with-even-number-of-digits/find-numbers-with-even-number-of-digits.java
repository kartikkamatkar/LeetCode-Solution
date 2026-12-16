class Solution {
    public int findNumbers(int[] nums) {
        int count = 0;
        for(int i = 0 ; i < nums.length ;i++){
            if(helper(nums[i])){
                count ++;
            }

        }
        return count ;
    }
    private boolean helper(int var ){
        int count = 0 ;
        while(var != 0){
            var /=10;
            count ++;
        }
        if(count % 2 == 0){
            return true;
        }
        return false;

    }
}