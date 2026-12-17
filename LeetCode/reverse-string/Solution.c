1// #include <stdio.h>
2// #include <string.h>
3// int main()
4// {
5//     char str[100];
6//     scanf("%[^\n]",str); 
7//     int len=strlen(str);
8//     for(int i=len;i>=0;i--)
9//     {
10//         printf("%c",str[i]);
11//     }
12// }
13
14
15void reverseString(char* s, int sSize) {
16    char temp;
17    for (int i = 0; i < sSize / 2; i++) {
18        temp = s[i];
19        s[i] = s[sSize - 1 - i];
20        s[sSize - 1 - i] = temp;
21    }
22}
23