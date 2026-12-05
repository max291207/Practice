#include<stdio.h>
void swap(int *a, int *b){
    int temp = *a;
    *a=*b;
    *b=temp;
}
int main(){
    int a,b;

    printf("enter two numbesr\n");
    scanf("%d %d", &a, &b);
    printf("before %d and %d \n", a, b);
    swap(&a, &b);
    printf("after: %d and %d", a, b);
    return 0;
}