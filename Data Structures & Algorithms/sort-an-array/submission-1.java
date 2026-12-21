class Solution {
    public static void merge(int[] arr , int start , int mid , int end){
        int[] merge = new int[end - start + 1];
        int left = start;
        int right = mid + 1 ;
        int k =0;


        while(left <= mid && right <= end){
            if(arr[left] <= arr[right]){
            merge[k++] = arr[left++];
            }else{
            merge[k++] = arr[right++];
            }
        }
        while(left <= mid){
        merge[k++] = arr[left++];
        }
        while(right <= end){
        merge[k++] = arr[right++];
        }
        for(int t = 0; t < merge.length; t++){
            arr[start + t] = merge[t];
        }
    }
    public static void sort(int[] arr , int start , int end){
        int mid = start + (end - start)/2;
        if(start == end) return ;
        sort(arr , start  , mid);
        sort(arr , mid + 1 , end);
        merge(arr , start, mid , end);
    }
    public int[] sortArray(int[] nums) {
        sort(nums , 0 , nums.length -1);    
        return nums;
    }
}