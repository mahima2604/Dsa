1bool isAnagram(char* s, char* t) {
2    int freq[256]={0};
3    if(strlen(s)!=strlen(t))
4    {
5        return false;
6    }
7    for(int i=0;s[i]!='\0';i++)
8    {
9        freq[s[i]]++;
10    }
11    for(int i=0;t[i]!='\0';i++)
12    {
13        freq[t[i]]--;
14    }
15    for(int i=0;i<256;i++)
16    {
17        if(freq[i]!=0)
18        {
19            return false;
20        }
21    }
22    return true;
23}