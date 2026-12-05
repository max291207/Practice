#include <stdio.h>

int main() {
    // Compile-time initialization of an unsorted array
    int arr[] = {42, 15, 89, 7, 23, 56, 3};

    // Calculate the number of elements in the array
    int n = sizeof(arr) / sizeof(arr[0]);

    printf("Unsorted array elements: ");
    for (int i = 0; i < n; i++) {
        printf("%d ", arr[i]);
    }
    printf("\n");

    for(int i = 0; i<n-1;i++){
        int smallest = arr[i], index = i;
        for(int j = i+1; j<n; j++){
            if(arr[j]<smallest){
                smallest = arr[j];
                index = j;
            }
        }
        int temp = arr[i];
        arr[i]=smallest;
        arr[index]=temp;
    }
    printf("sorted array: ");
    for (int i = 0; i < n; i++) {
        printf("%d ", arr[i]);
    }
    printf("\n");
    return 0;
}
