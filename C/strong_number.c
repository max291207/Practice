#include<stdio.h>
int get_factorial(int number);

int main()
{
    int n;
    printf("Enter a number : ");
    scanf("%d", &n);
    int original = n;
    int digit, sum=0;
    while (n!=0)
    {
        digit = n%10;
        sum += get_factorial(digit);
        n = n/10;
    }
    
    if (original==sum)
    {
    printf("Sum = %d, Entered number is a strong number", sum);
    }
    else
    {
    printf("Sum = %d, Entered number is not a strong number", sum);
    }    
}

int get_factorial(int number)
{
    int factorial = 1;
    for (int i = 1; i<=number; i++)
    {
        factorial *= i;
    }
    return factorial;
}