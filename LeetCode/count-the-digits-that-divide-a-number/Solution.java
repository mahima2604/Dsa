1class Solution {
2    public int countDigits(int num) {
3        int digit=0;
4        int count=0;
5        int val=num;
6        while(num!=0){
7            digit=num%10;
8            if(val%digit==0){
9               count++;
10            }
11            num=num/10;
12        }
13        return count;
14    }
15}