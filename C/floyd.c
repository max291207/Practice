#include<stdio.h>
int main(void)
{
    int lines;
    printf("Enter the number of lines : ");
    scanf("%d", &lines);  
    int j = 1;
    for (int i = 1; i<=lines; i++)
    {
        int k=1;
        for(; k<=i; j++)
        {
            k++;
            printf("%d ", j);
        }
        printf("\n");
    }
}