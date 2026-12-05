#include<stdio.h>
#include<math.h>
int isArmstrongeven3(int num){
    if(num-1000<0 && num%2==0){
        int sum=0, digit, copy=num;
        while(num!=0){
            digit=num%10;
            sum += pow(digit, 3);
            num/=10;
        }
        if(copy==sum){
            return 1;
        }
        else
        return 0;
    }
    else{
        return 0;
    }
}
int main(){
    int n;
    printf("enter n: "); scanf("%d", &n);
    int arr[n][n];
    for (int i =0; i<n; i++){
        for(int j=0; j<n; j++){
            printf("enter: ");
            scanf("%d", &arr[i][j]);
        }
    }
    for (int i =0; i<n; i++){
        for(int j=0; j<n; j++){
            printf("%d\t", arr[i][j]);
        }
        printf("\n");
    }
    printf("\n");
    for(int i=0; i<n; i++){
        for(int j=0; j<n-1; j++){
            for(int k=0; k<n-1-j; k++){
                if (arr[k][i]>arr[k+1][i]){
                    int temp = arr[k][i];
                    arr[k][i] = arr[k+1][i];
                    arr[k+1][i] = temp;
                }
            }
        }
    }
    printf("\n");
    for (int i =0; i<n; i++){
        for(int j=0; j<n; j++){
            printf("%d\t", arr[i][j]);
        }
        printf("\n");
    }
    printf("\n");
    for (int i =0; i<n; i++){
        for(int j=0; j<n; j++){
            if(isArmstrongeven3(arr[i][j])){
                printf("0\t");
            }
            else{
                printf("%d\t", arr[i][j]);
            }
        }
        printf("\n");
    }
}