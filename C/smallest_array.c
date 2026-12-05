#include <stdio.h>

int main()
{
    int size;
    printf("size: ");
    scanf("%d", &size);
    int arr[size];

    for (int i = 0; i<size; i++)
    {
        int element;
        printf("Enter %d index element : ", i);
        scanf("%d", &element);
        arr[i] = element;
    }
    int smallest = arr[0];
    for (int i = 1; i<size; i++)
    {
        if (arr[i]<smallest)
        smallest = arr[i];
    }
    printf("smallest : %d", smallest);
    return 0;
}