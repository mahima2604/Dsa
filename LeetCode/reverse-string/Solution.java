1class Solution {
2    public void reverseString(char[] s) {
3        int n = s.length;
4
5        for(int i = 0; i < n / 2; i++) {
6            char temp = s[i];
7            s[i] = s[n - 1 - i];
8            s[n - 1 - i] = temp;
9        }
10    }
11}