#include<stdio.h>

int main()
{
    int n, rev, d, num;
    printf("Enter the number : ");
    scanf("%d", &n);
    num=n;
    while(n>0)
    {
        d=n%10;
        rev=rev*10+d;
        n/=10;
    }
    printf("%d\n", rev);
    printf("see i told you it was a garbage value\n");
    if (num==rev)
    printf("Palindrome Number");
    else
    printf("Not a Palindrome Number");
    return 0;
}