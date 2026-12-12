class Solution {
    // private static void merge(int[] arr , int left , int mid , int right){
    //     int[] merge = new int[right - left + 1];
    //     int i = left ;
    //     int j = mid + 1; 
    //     int k = 0;
    //     while(i <= mid && j <= right){
    //         if(arr[i] <= arr[j]){
    //             merge[k++] = arr[i++];
    //         }else{
    //             merge[k++] = arr[j++];
    //         }
    //     }
    //     while(i <= mid){
    //          merge[k++] = arr[i++];
    //     }
    //     while(j <= right){
    //          merge[k++] = arr[j++];
    //     }
    //     for(int t = 0 ; t < merge.length ; t++){
    //         arr[left + t] = merge[t];
    //     }
    // }
    // private static void sort(int[] arr , int left , int right){
    //     int mid = left + (right - left)/2;
    //     if(left >= right ) return ;
    //     sort(arr , left , mid);
    //     sort(arr , mid + 1 , right);
    //     merge(arr , left , mid , right);
    // }
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int count = 0; 
        for(int i = 0 ; i < nums1.length ; i++){
            if(nums1[i] == 0 && count < n){
                nums1[i] = nums2[count++];      
            }
        }
        // sort(nums1 , 0 , nums1.length -1);
        Arrays.sort(nums1);

    }
}