public class BubbleSort {
    static void main() {

        int[] arr = {64, 25, 12, 22, 11};
        int[] arrSorted = {11, 12, 22, 25, 64};
        bubbleSort(arr);

        for (int ele : arrSorted) {
            System.out.printf("%d ", ele);
        }
    }

    static void bubbleSort(int[] arr) {


        for (int i = 0; i < arr.length - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < arr.length - 1 - i; j++) {

                if (arr[j] > arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }
}

