#include<stdio.h>

int main()
{
    int n, digit, sum;
    printf("Enter a Number : ");
    scanf("%d", &n);
    while(n>=10)
    {
        sum = 0;
        while(n!=0)
        {
            digit = n%10;
            sum += digit;
            n = n/10;
        }
        n = sum;
    }
    printf("The generic root of the number is : %d", n);
    return 0;
}