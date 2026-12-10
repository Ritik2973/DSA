class Solution {
    int expand(String s, int left, int right) {
        while (left >= 0 && right < s.length()
                && s.charAt(left) == s.charAt(right)) {

            left--;
            right++;
        }return right - left - 1;
    }
    public String longestPalindrome(String s) {
        int start = 0;
        int max = 0;
        for (int i = 0; i < s.length(); i++) {
            int odd = expand(s, i, i);
            int even = expand(s, i, i + 1);
            int currMax = Math.max(odd, even);
            if (currMax > max) {
                max = currMax;
                start = i - (currMax - 1) / 2;
            }
        }return s.substring(start, start + max);
    }
}