public class MissingNumbers {

    static void main() {

        int[] arr = {4, 3, 2, 7, 8, 2, 3, 1};
        int[] missing = missingNumbers(arr);
        System.out.println("missing numbers:");
        for (int ele : missing) {
            System.out.printf("%d ", ele);
        }
    }

    static int[] missingNumbers(int[] arr) {
        int numOfMissing = 0;
        for (int i = 0; i < arr.length; i++) {

            while (arr[i] != i + 1) {

                int numIndex = arr[i] - 1;

                if (arr[numIndex] == numIndex + 1 && arr[i] == numIndex + 1 ) {
                    if(numIndex < i) {
                        numOfMissing++;
                    }
                    break;
                } else {
                    numIndex = arr[i] - 1;
                    int temp = arr[i];
                    arr[i] = arr[numIndex];
                    arr[numIndex] = temp;
                }
            }
        }
        System.out.println("Sorted Array:");
        for (int ele : arr) {
            System.out.printf("%d ", ele);
        }
        System.out.println();

        int[] missingElements = new int[numOfMissing];
        int k = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != i+1) {
                missingElements[k++] = i+1;
            }
        }
        return missingElements;
    }
}
