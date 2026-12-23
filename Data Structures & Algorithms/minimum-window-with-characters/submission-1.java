class Solution {
    public String minWindow(String s, String t) {
        int[] need = new int[128];
        int[] window = new int[128];
        int left = 0, bestLen = Integer.MAX_VALUE, bestStart = 0;

        for (int i = 0; i < t.length(); i++) {
            need[t.charAt(i)]++;
        }
        // NEW
        int missing = t.length();

        for (int right = 0; right < s.length(); right++) {
            char added = s.charAt(right);
            window[added]++;
            // NEW: did we need this letter?
            if (window[added] <= need[added])
                missing--;

            // CHANGED: was cover(window, need)
            while (missing == 0) {
                int len = right - left + 1;
                if (len < bestLen) {
                    bestLen = len;
                    bestStart = left;
                }
                char removed = s.charAt(left);
                window[removed]--;
                // NEW: do we have too few of it now?
                if (window[removed] < need[removed])
                    missing++;
                left++;
            }
        }

        if (bestLen == Integer.MAX_VALUE) {
            return "";
        }

        return s.substring(bestStart, bestStart + bestLen);
    }

    public static boolean cover(int[] window, int[] need) {
        for (int c = 0; c < window.length; c++) {
            if (window[c] < need[c])
                return false;
        }
        return true;
    }
}
