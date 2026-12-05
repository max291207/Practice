#include <stdio.h>

int calculate_average(int a, int b, int c, int d, int e)
{
    return (a + b + c + d + e) / 5;
}

int main(void)
{
    int mark1, mark2, mark3, mark4, mark5;
    int average;

    printf("Enter 5 test results: ");
    scanf("%d %d %d %d %d", &mark1, &mark2, &mark3, &mark4, &mark5);

    if (mark1 < 0 || mark1 > 100 ||
        mark2 < 0 || mark2 > 100 ||
        mark3 < 0 || mark3 > 100 ||
        mark4 < 0 || mark4 > 100 ||
        mark5 < 0 || mark5 > 100)
    {
        printf("Invalid mark.\n");
        return 0;
    }

    average = calculate_average(mark1, mark2, mark3, mark4, mark5);

    printf("Average: %d\n", average);

    if (average >= 90)
    printf("Grade: A\n");
    else if (average >= 75)
    printf("Grade: B\n");
    else if (average >= 60)
    printf("Grade: C\n");
    else if (average >= 40)
    printf("Grade: D\n");
    else
    printf("Grade: F\n");

    if (average >= 40)
    printf("Result: Passed\n");
    else
    printf("Result: Failed\n");

    return 0;
}