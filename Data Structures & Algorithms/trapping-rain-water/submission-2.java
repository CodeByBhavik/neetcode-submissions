class Solution {
    public int trap(int[] height) {
        int[] leftMax = new int[height.length];
        leftMax[0] = height[0];
        for (int i = 1; i < height.length; i++) {
            if (leftMax[i - 1] < height[i]) {
                leftMax[i] = height[i];
            } else {
                leftMax[i] = leftMax[i - 1];
            }
        }
        int[] rightMax = new int[height.length];
        rightMax[height.length - 1] = height[height.length - 1];
        for (int i = height.length - 2; i >= 0; i--) {
            if (rightMax[i + 1] < height[i]) {
                rightMax[i] = height[i];
            } else {
                rightMax[i] = rightMax[i + 1];
            }
        }
        int total = 0;
        for(int i = 0; i < height.length ; i++){
            total += Math.min(leftMax[i] , rightMax[i]) - height[i];
        }
        return total;
    }
}
