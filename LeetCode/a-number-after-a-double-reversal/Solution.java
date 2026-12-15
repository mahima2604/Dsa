1class Solution {
2    public boolean isSameAfterReversals(int num) {
3        if (num == 0) return true;
4        return num % 10 != 0;
5    }
6}
7