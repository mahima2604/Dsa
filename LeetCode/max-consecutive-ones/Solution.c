1int findMaxConsecutiveOnes(int* nums, int numsSize) {
2    int count=0,maxcount=0;
3    for(int i=0;i<numsSize;i++)
4    {
5        if(nums[i]==1)
6        {
7            count++;
8        }
9        else
10        {
11            if(maxcount<count)
12            {
13                maxcount=count;     
14            }
15            count=0;
16        }
17        if(maxcount<count)
18        {
19        maxcount=count;
20        }
21    }
22    return maxcount;
23}