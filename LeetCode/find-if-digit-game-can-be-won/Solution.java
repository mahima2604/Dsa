1class Solution {
2    public boolean canAliceWin(int[] nums) {
3        int sum1 = 0;
4        int sum2 = 0;
5
6        for(int i = 0; i < nums.length; i++) {
7            if(nums[i] < 10) {
8                sum1 += nums[i];
9            }
10            else {
11                sum2 += nums[i];
12            }
13        }
14
15        return sum1 != sum2;
16    }
17}