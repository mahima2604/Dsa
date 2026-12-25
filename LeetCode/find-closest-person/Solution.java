1class Solution {
2    public int findClosest(int x, int y, int z) {
3        int d1 = Math.abs(x - z);
4        int d2 = Math.abs(y - z);
5
6        if (d1 < d2)
7            return 1;
8        else if (d1 > d2)
9            return 2;
10        else
11            return 0;
12    }
13}