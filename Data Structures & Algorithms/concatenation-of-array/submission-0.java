class Solution {
    public int[] getConcatenation(int[] nums) {
        int[] num = new int[nums.length * 2];
        for(int i = 0; i < num.length ; i++){
            if(i < nums.length){
                num[i] = nums[i];
            }else{
                num[i] = nums[i - nums.length];
            }
        }
        return num;
    }
}