class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int left = 0;
        int[] count = new int[26];

        for (int i = 0; i < s1.length(); i++) {
            count[s1.charAt(i) - 'a']++;
        }
        for (int right = s1.length() - 1; right < s2.length(); right++) {
            int[] window = new int[26];
             if ((right - left + 1) > s1.length())
                left++;
            String s = s2.substring(left, right + 1);

            for (int i = 0; i < s.length(); i++) {
                window[s.charAt(i) - 'a']++;
            }
            int checker = 0;
            for (int i = 0; i < count.length; i++) {
                if (count[i] > 0 && window[i] > 0 && count[i] == window[i])
                    checker += count[i];
                if (checker == s1.length())
                    return true;
            }
        }
        return false;
    }
}
