#include <stdio.h>

int main()
{
    int size;
    printf("size: ");
    scanf("%d", &size);
    int arr[size];

    char choice;
    printf("asc or desc(a or d): ");
    scanf(" %c", &choice);

    for (int i = 0; i<size; i++)
    {
        int element;
        printf("Enter %d index element : ", i);
        scanf("%d", &element);
        arr[i] = element;
    }



    switch(choice)
    {
        case 'a':
        for (int j = 0; j<size-1; j++)
        {
            for (int i = 0; i<size-j-1; i++)
            {
                if (arr[i+1] < arr[i])
                {
                    int temp = arr[i+1];
                    arr[i+1] = arr[i];
                    arr[i] = temp;
                }
            }
        }
        break;
        case 'd':
        for (int j = 0; j<size-1; j++)
        {
            for (int i = j; i<size-1; i++)
            {
                if (arr[i+1] > arr[i])
                {
                    int temp = arr[i+1];
                    arr[i+1] = arr[i];
                    arr[i] = temp;
                }
            }
        }
        break;      
    }

    for (int i = 0; i<size; i++)
    printf("%d ", arr[i]);
    return 0;
}