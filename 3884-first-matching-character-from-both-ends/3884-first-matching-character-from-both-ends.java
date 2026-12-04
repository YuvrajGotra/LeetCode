class Solution {
    public int firstMatchingIndex(String s) {
        int l = s.length();

        for(int i = 0; i < l; i++) {
            int t = l-i-1;

            if(s.charAt(i) == s.charAt(t)) {
                return i;
            }

        }

        return -1;
    }
}