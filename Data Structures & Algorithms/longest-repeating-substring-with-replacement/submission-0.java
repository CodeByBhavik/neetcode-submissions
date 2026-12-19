class Solution {
    public static int maxCount(int[] arr){
        int L = 0;
        for(int i = 0; i < arr.length ; i++){
            if(L < arr[i]){
                L = arr[i];
            }
        }
        return L;
    }
    public int characterReplacement(String s, int k) {
        int[] count = new int[26];
        int left = 0;
        int best = 0;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            count[c - 'A']++;
            while ((right - left + 1) - maxCount(count) > k) {
              count[s.charAt(left) - 'A']--;
              left++;
            }
           best = Math.max(right - left + 1 , best);
        }
        return best;
    }
}
