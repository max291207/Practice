#include<stdio.h>

int main()
{
    int n, k = 1;
    printf("enter number of lines : ");
    scanf("%d", &n);
    for (int i = 0; i<n; i++)
    {
        for (int j = 0; j<=i; j++)
        {
            printf("%d ", k);
            k++;
        }
        printf("\n");
    }
    return 0;           
}       