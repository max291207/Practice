#include<stdio.h>

int main()
{
    int a,b, remainder = -1, p, q;
    printf("Enter two numbers(a>b only): ");
    scanf("%d %d", &a, &b);
    while (remainder!=0)
    {
        remainder = a%b;
        a = b;
        if (remainder!=0)
        b = remainder;
    }
    printf("gcd = %d", b);

    /*

    r = a/b + a%b
    a - (a/b)b = r
    
    a = bx + c

    153 = 74(2) + 5
    74 = 5(14) + 4
    5 = 4(1) + 1
    4 = 1(4) + 0

    1 = 5 - 4(1)
    1 = 5 - (74-5(14))(1)

    current_b = (current_a or Old_b) - (current_b or Old_r)*(current_a or Old_b / current_b or Old_r)
    current_b = (Old_b) - (Old_r)(Old_b / Old_r)
    current_b = (current_a) - (current_b)*(current_a / Old_r)
    */

    // reversal process

    b = a - b*(a/b);
    

    return 0;
}