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
            if (heights[left] > heights[right]) {
                right--;
            } else {
                left++;
            }
            //    if(Math.min(heights[left] , heights[right]) && max > findMin(heights[left] ,
            //    heights[right]) * (right - left)){
            //         left++;
            //    }else{
            //     right--;
            //     max = findMin(heights[left] , heights[right]) * (right - left) ;
            //    }
        }
        return max;
    }
}
