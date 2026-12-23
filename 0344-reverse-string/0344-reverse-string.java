class Solution {
    public void recursive_reverseString(char[] s, int i, int j) {
        if(i > j) return ;
        
        char t = s[i];
        s[i] = s[j];
        s[j] = t;

        recursive_reverseString(s, i+1, j-1);
    }

    public void reverseString(char[] s) {
        recursive_reverseString(s, 0, s.length-1);
    }
}