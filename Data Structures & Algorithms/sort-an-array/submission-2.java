class Solution {
    public static void merge(int[] arr, int start, int mid, int end) {
        int[] temp = new int[end - start + 1];
        int left = start;
        int right = mid + 1;
        int k = 0;
        while (left <= mid && right <= end) {
            if (arr[left] < arr[right]) {
                temp[k++] = arr[left++];
            } else {
                temp[k++] = arr[right++];
            }
        }
        while (left <= mid) {
            temp[k++] = arr[left++];
        }
        while (right <= end) {
            temp[k++] = arr[right++];
        }

        for (int t = 0; t < temp.length; t++) {
            arr[start + t] = temp[t];
        }
    }

    public static void sort(int[] arr, int start, int end) {
        if (start == end)
            return;
        int mid = start + (end - start) / 2;
        sort(arr, start, mid);
        sort(arr, mid + 1, end);
        merge(arr, start, mid, end);
    }
    public static int[] sort(int[] arr) {
        sort(arr, 0, arr.length - 1);
        return arr;
    }

    public int[] sortArray(int[] nums) {
        return sort(nums);
    }
}