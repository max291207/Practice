public class CycleSort {
    static void main() {
//        int[] arr = {7, 2, 9, 4, 1, 5, 8, 3, 6};
//        cycleSort(arr);
//        for (int ele : arr) {
//            System.out.printf("%d ", ele);
//        }
        int[] missingNumber = {0 ,1};
        System.out.println(missingNumber(missingNumber));
    }

    static void cycleSort(int[] arr) {

        for(int i=0; i<arr.length; i++) {
            int index = arr[i] - 1;
            while(arr[i] != arr[index]){
                index = arr[i] - 1;
                int temp = arr[i];
                arr[i] = arr[index];
                arr[index] = temp;
            }
        }
    }

    static int missingNumber(int[] arr){
        for(int i=0; i<arr.length; i++){
            while(arr[i] != i) {
                int index = arr[i];
                if(arr[i] == arr.length || arr[i] == -1){
                    arr[i] = -1;
                    break;
                }
                else{
                    int temp = arr[index];
                    arr[index] = arr[i];
                    arr[i] = temp;
                }
            }
        }
        for(int i=0; i<arr.length; i++) {
            if(arr[i] == -1) {
                return i;
            }
        }
        return arr.length;
    }
}
