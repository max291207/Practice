#include<stdio.h>

int main()
{
    int n,m;
    printf("enter n and m: ");
    scanf("%d%d",&n, &m);
    int arr1[n][m], arr2[n][m];

    for (int i = 0; i<n; i++)
    {
        for (int j = 0; j<m; j++)
        {
            int element;
            printf("enter %dx%d : ", i, j);
            scanf("%d", &element);
            arr1[i][j]=element;
        }
    }
    printf("matrix A\n");
    for (int i = 0; i<n; i++)
    {
        printf("[");    
        for (int j = 0; j<m; j++)
        {
            printf("%d ", arr1[i][j]);
        }
        printf("]\n");    
    }
    printf("\n");

    printf("transposed matrix\n");
    for (int i = 0; i<n; i++)
    {
        printf("[");
        for (int j = 0; j<m; j++)
        {
            arr2[i][j]=arr1[j][i];
            printf("%d ", arr2[i][j]);
        }
        printf("]\n");
    }
    return 0;
}