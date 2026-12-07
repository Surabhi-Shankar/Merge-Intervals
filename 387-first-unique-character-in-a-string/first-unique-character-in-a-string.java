class Solution {
    public int firstUniqChar(String s) {
        HashMap<Character , Integer> l = new HashMap<Character , Integer>();
        for(int i = 0; i < s.length() ; i++) {
            char c = s.charAt(i);
            l.put(c, l.getOrDefault(c , 0) + 1);
        }
        for(int i = 0; i < s.length() ; i++) {
            if (l.get(s.charAt(i)) == 1)  {
                return i;
            }
        }
        return -1;
    }
}