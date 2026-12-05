#include<stdio.h>

int main()
{
    int l, m, n;
    printf("enter l m n : \n");
    scanf("%d %d %d", &l, &m, &n);
    int arr1[l][m], arr2[m][n], arr3[l][n];

    //input arr2
    printf("enter mat1\n");
    for (int i = 0; i<l; i++)
    {
        for (int j = 0; j<m; j++)
        {
            scanf("%d", &arr1[i][j]);
        }
    }
    printf("enter mat2\n");    
    //input arr2
    for (int i = 0; i<l; i++)
    {
        for (int j = 0; j<m; j++)
        {
            scanf("%d", &arr2[i][j]);
        }
    }

    //multiplication
    for (int i = 0; i<l; i++)
    {
        for (int k = 0; k<n; k++)
        {
            int sum=0;
            for (int j = 0; j<m; j++)
            {
                sum += arr1[i][j]*arr2[j][k];
            }
            arr3[i][k] = sum;    
        }
    }

    for (int i = 0; i<l; i++)
    {
        for (int j = 0; j<m; j++)
        {
            printf("%d ", arr3[i][j]);
        }
        printf("\n");
    }
    
    return 0;
}