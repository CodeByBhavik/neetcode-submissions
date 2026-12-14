class Solution {
    public void rotate(int[] nums, int k) {
        for(int i = 0 ; i < (k % nums.length) ; i++){
            int lastEl = nums[nums.length -1];
            
            for(int j = nums.length -1; j >= 1 ; j--){
                // int temp = nums[j]; 
                nums[j] = nums[j-1];
                // nums[j-1] = temp;
            }
            nums[0] = lastEl;
        }
    }
}