
public class BinarySearch2D {
    public static void main(String[] args) { // getIntIndexSortedMod doesnt work, give up

        int[][] grid = {
                {1, 2, 3},
                {4, 5, 6},
                {11, 12, 13}
        };
        int[] targetIndex = {-1, -1};

        for (int[] array : grid) {
            for (int element : array) {
                getIntIndexSorted(grid, element, targetIndex);
                System.out.printf("[ %d, %d ] ", targetIndex[0], targetIndex[1]);
            }
            System.out.println();
        }
    }

    private static void getIntIndex(int[][] grid, int ele, int[] index) { // for a specific way of sorting 2d array
        int rows = grid.length;
        int columns = grid[0].length;

        int a = 0, b = columns - 1;

        while (a != rows - 1 || b != 0) {
            if (ele < grid[a][b]) {
                b--;
            } else {
                a++;
            }
            if (grid[a][b] == ele) {
                index[0] = a;
                index[1] = b;
                break;
            }
        }
    }

    private static void getIntIndexSorted(int[][] grid, int target, int[] index) { // doesnt work when element not in array
        int rows = grid.length;
        int columns = grid[0].length;

        int rowStart = 0;
        int rowEnd = rows - 1;
        int rowMid = rowEnd / 2;

        int columnStart = 0;
        int columnEnd = columns - 1;
        int columnMid = 0;


        while (rowEnd != rowStart) {
            rowMid = (rowEnd + rowStart) / 2;
            if (target < grid[rowMid][columnMid]) {
                if (rowMid > 0 && target > grid[rowMid - 1][columns - 1]) {
                    rowEnd = rowMid; // to add to index[] no logic with
                    break; // to take care of the same line target being higher
                }
                rowEnd = rowMid - 1;
            } else {
                if (rowMid < rows - 1 && target < grid[rowMid + 1][0]) {
                    rowEnd = rowMid;
                    break; // to take care of the same line target being lower
                }
                rowStart = rowMid + 1;
            }
        }
        int rowTarget = rowEnd;
        index[0] = rowTarget;
        int columnTarget;
        while (columnEnd != columnStart) {
            columnMid = (columnStart + columnEnd) / 2;  // {  1,  2,  3 },

            if (target < grid[rowTarget][columnMid]) {     // {  4,  5,  6 },
                columnEnd = columnMid - 1;              // { 11, 12, 13 }
            } else if (target > grid[rowTarget][columnMid]) {
                columnStart = columnMid + 1;
            } else {
                columnEnd = columnMid; // purely - for result
                break;
            }
        }
        index[1] = columnEnd;
    }

    private static int binarySearch2D(int[][] grid, int row, int start, int end, int target) {
        while (start <= end) {
            int mid = (start + end) / 2;
            if (target == grid[row][mid]) {
                return mid;
            } else if (target < grid[row][mid]) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return -1;
    }

    private static void getIntIndexSortedMod(int[][] grid, int target, int[] index) { // doesnt work
        int rows = grid.length;
        int columns = grid[0].length;

        int rowStart = 0;
        int rowEnd = rows - 1;

        int columnEnd = columns - 1;
        int columnMid = columnEnd / 2;


        while (rowEnd != (rowStart + 1)) {
            int rowMid = (rowEnd + rowStart) / 2;
            if (target < grid[rowMid][columnMid]) {
                rowEnd = rowMid;
            } else {
                rowStart = rowMid;
            }
        }

        if (target == grid[rowStart][columnMid] || target == grid[rowEnd][columnMid]) {
            index[0] = (target == grid[rowStart][columnMid]) ? rowStart : rowEnd;
            index[1] = columnMid;

        } else {
            int i;
            int mid = -1;
            for (i = rowStart; i <= rowStart + 1; i++) {

                int start = 0;
                int end = columnMid - 1;

                mid = binarySearch2D(grid, i, start, end, target);

                start = columnMid + 1;
                end = grid[0].length - 1;
                if(mid == -1) {
                    mid = binarySearch2D(grid, i, start, end, target);
                }
                if(mid != -1){
                    break;
                }
            }
            if (mid != -1) {
                index[0] = i;
                index[1] = mid;
            }
        }
    }
}

