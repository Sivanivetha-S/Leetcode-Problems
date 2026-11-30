class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> hs = new HashSet<>();
        int i = 0, ans = 0;

        for (int j = 0; j < s.length(); j++) {
            char c = s.charAt(j);
            while (hs.contains(c)) {
                hs.remove(s.charAt(i));
                i++;
            }
            hs.add(c);
            ans = Math.max(ans, j - i + 1);
        }
        return ans;
    }
}
