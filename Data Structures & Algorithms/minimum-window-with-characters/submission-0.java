class Solution {
    public String minWindow(String s, String t) {
        int[] need = new int[128];
        int[] window = new int[128];
        int left = 0, bestLen = Integer.MAX_VALUE, bestStart = 0;

        for(int i = 0; i < t.length() ; i++){
            need[t.charAt(i)]++;
        }
        for (int right = 0; right < s.length(); right++) {
            window[s.charAt(right)]++;
            while(cover(window , need)){
                int len = right - left + 1;
                if(len < bestLen){
                    bestLen = len;
                    bestStart = left;
                }
                window[s.charAt(left)]--;
                left++;
            }
        }

        if(bestLen == Integer.MAX_VALUE){
            return "";
        }

        return s.substring(bestStart , bestStart + bestLen);
    }

    public static boolean cover(int[] window , int[] need){
        for(int c = 0; c < window.length ; c++){
            if(window[c] < need[c]) return false;
        }
        return true;
    }
}
