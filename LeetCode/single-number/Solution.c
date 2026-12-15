1int singleNumber(int* nums, int numsSize) {
2    int result=0;
3    for(int i=0;i<numsSize;i++)
4    {
5        result^=nums[i];
6    }
7    return result;
8}