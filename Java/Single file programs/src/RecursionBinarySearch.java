public class RecursionBinarySearch {
    static void main() {
        System.out.println(binarySearch(new int[]{1,4,7,9}, 8, 0, 3));
    }

    static int binarySearch(int[] arr, int target, int low, int high) {
        int mid = low + (high - low) / 2;
        if (high <= low){
            return -1;
        }
        else if (target == arr[mid]){
            return mid;
        }
        else if (target < arr[mid]) {
            high = mid - 1;
        }
        else{
            low = mid + 1;
        }
        return binarySearch(arr, target, low, high);
    }
}
