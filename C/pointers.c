#include<stdio.h>
int main(){
    int size;
    printf("enter size: ");
    scanf("%d", &size);
    int arr[size];
    printf("enter elements:\n");
    for (int i = 0; i<size; i++){
        scanf("%d", arr+i);
    }
    int *ptr = arr;
    for (int i = 0; i<size; i++){
        if (*(arr+i)>*ptr){
            *ptr = *(arr+i);
        }
    }
    printf("max is = %d", *ptr);
    return 0;
}
