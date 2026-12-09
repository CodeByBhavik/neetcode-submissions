class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] output = new int[nums.length];
        for (int i = 0; i < nums.length; i++) { // i = the one being covered
            int product = 1; // start at 1, not 0
            for (int j = 0; j < nums.length; j++) { // j walks over everyone
                if (j != i) { // skip yourself
                    product *= nums[j];
                }
            }
            output[i] = product;
        }
        return output;
    }
}
