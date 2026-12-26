1class Solution {
2    public int singleNumber(int[] nums) {
3        int result=0;
4        for(int i=0;i<nums.length;i++)
5        {
6           result^=nums[i];
7        }
8        return result;
9    }
10}
11