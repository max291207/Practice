
#include<stdio.h>

int main()
{
    int n, sum=0;
    printf("enter number : ");
    scanf("%d", &n);
    for (int i = 1; i <= n/2.0; i++)
    {
        if (n%i==0)
        sum+=i;
    }
    printf("%d", sum);
    return 0;
}