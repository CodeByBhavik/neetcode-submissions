class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Set<Integer> window = new HashSet<>(); // the last k numbers seen
        for (int right = 0; right < nums.length; right++) {
            if (window.contains(nums[right]))
                return true; // a copy within k steps
            window.add(nums[right]);
            if (window.size() > k) {
                window.remove(nums[right - k]); // oldest number slides out on the left
            }
        }
        return false;
    }
}