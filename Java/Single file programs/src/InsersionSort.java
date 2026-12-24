public class InsersionSort {
    static void main() {
        int[] arr = {64, 25, 12, 22, 11};
        insersionSort(arr);
        for (int ele : arr) {
            System.out.printf("%d ", ele);
        }
    }

    static void insersionSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int insertee = arr[i + 1];
            for (int j = i; j >= 0; j--) {
                if (insertee < arr[j]) {
                    arr[j + 1] = arr[j];
                    arr[j] = insertee;
                } else {
                    break;
                }
            }
        }
    }

    static void insersionSortMod(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int insertee = arr[i + 1];
            int j = i;
            while (j >= 0 && arr[j] > insertee) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = insertee;
        }
    }

}
