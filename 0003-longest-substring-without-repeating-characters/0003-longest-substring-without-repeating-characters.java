class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> hs = new HashSet<>();
        int left = 0;
        int right = 0;
        int max = 0;
        int n = s.length();
        while(right < n) {
            while(hs.contains(s.charAt(right))) {
                hs.remove(s.charAt(left));
                left++;
            }
            hs.add(s.charAt(right));
            max = Math.max(max, right - left + 1);
            right++;
        }return max;
    }
}
