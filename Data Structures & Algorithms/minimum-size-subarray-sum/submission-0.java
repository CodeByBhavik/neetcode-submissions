class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int sum = 0, left = 0, minLen = nums.length;
        for (int i = 0; i < nums.length; i++) sum += nums[i];

        if (sum < target)
            return 0;
        sum = 0;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];

            while (sum >= target) {
                minLen = Math.min(minLen, right - left + 1);
                sum -= nums[left];
                left++;
            }
        }
        return minLen;
    }
}