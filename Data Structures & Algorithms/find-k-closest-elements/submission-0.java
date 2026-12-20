class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int a = Math.abs(x - arr[left]);
            int b = Math.abs(x - arr[right]);
            if (right - left + 1 == k)
                break;
            if (a < b || a == b) {
                right--;
            } else {
                left++;
            }
        }
        List<Integer> list = new ArrayList<>();
        for (int i = left; i <= right; i++) {
            list.add(arr[i]);
        }
        return list;
    }
}