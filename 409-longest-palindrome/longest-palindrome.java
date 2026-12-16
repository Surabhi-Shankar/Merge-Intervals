class Solution {
    public int longestPalindrome(String s) {
       HashMap<Character , Integer> count = new HashMap<>();
       for(char c : s.toCharArray()) {
        count.put(c , count.getOrDefault(c , 0) + 1);
       }
       int r = 0;
       boolean odd = false;
       for(int freq : count.values()) {
        if((freq % 2) == 0) {
            r += freq;
        } else {
            r += freq - 1;
            odd = true;
        }
       }
       if(odd) {
        return r + 1;
       }
       return r;
    }
}