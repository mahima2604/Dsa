1class Solution {
2    public int reverseBits(int n) {
3        int result=0;
4        for(int i=0;i<32;i++){
5            int digit=n%2;
6            result=result*2+digit;
7            n=n/2;
8        }
9        return result;
10    }
11}