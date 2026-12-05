#include<stdio.h>
int main(){
    int n, int m;
    printf("enter nxmxl: ");
    scanf("%d %d %d", &n, &m, &l);
    int arr[n][m][l];
    for(int i = 0 ; i<n; i++){
        for(int j = 0; j<m; j++){
            for(int k = 0; k<l; k++){
                printf("enter %dx%dx%d: ", n, m, l);
                scanf("%d", *(*(arr+i)+j)+k);
            }
        }
    }
    int (*p)[m][l]=arr;
    printf("the corner elemetns are: %d %d %d %d %d %d %d %d"
    ,*p[0][0][0],*p[0][m][l],*p[0][m][0],*p[0][0][l],*p[n][0][0],*p[n][m][0],*p[n][0][l],*p[n][m][l]);
    return 0;
}