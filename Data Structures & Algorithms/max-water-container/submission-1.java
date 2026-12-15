class Solution {
    public int maxArea(int[] heights) {
        int left = 0;
        int right = heights.length - 1;
        int max = 0;
        while (left < right) {
            int area = Math.min(heights[left], heights[right]) * Math.abs(left - right);
            if (area > max) {
                max = area;
            }
            if (heights[left] < heights[right]) {
                int h = heights[left];
                while (left < right && heights[left] <= h) left++; // skip walls no taller than h
            } else {
                int h = heights[right];
                while (left < right && heights[right] <= h) right--;
            }
            
        }
        return max;
    }
}
