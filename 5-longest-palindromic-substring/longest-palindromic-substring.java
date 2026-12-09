class Solution {
    public String longestPalindrome(String s) {
        int n = s.length();
        if (n < 2) return s;

        char[] chars = s.toCharArray();
        int maxStart = 0;
        int maxLen = 1;

        for (int i = 0; i < n; ) {
            if (n - i <= maxLen / 2) break;

            int left = i;
            int right = i;

            while (right < n - 1 && chars[right] == chars[right + 1]) {
                right++;
            }

            i = right + 1;

            while (left > 0 && right < n - 1 && chars[left - 1] == chars[right + 1]) {
                left--;
                right++;
            }

            int newLen = right - left + 1;
            if (newLen > maxLen) {
                maxLen = newLen;
                maxStart = left;
            }
        }

        return new String(chars, maxStart, maxLen);
    }
}
