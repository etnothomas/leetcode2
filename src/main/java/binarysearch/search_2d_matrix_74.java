package binarysearch;

public class search_2d_matrix_74 {

    public static int getSmallestPositive(int x, int y){
        if (x < 0) return y;
        else if (y < 0) return x;
        else return Math.min(x, y);
    }
    public static int searchInsert(int[][] matrix, int target, int low, int high){
        int middle = low + (high - low) / 2;
        if (low > high) return getSmallestPositive(low, high);
        else if (matrix[middle][0] == target) return middle;
        else if (matrix[middle][0] < target) return searchInsert(matrix, target, middle + 1, high);
        else return searchInsert(matrix, target, low, middle - 1);
    }

    public static int search(int[] nums, int target, int low, int high){
        int middle = low + (high - low) / 2;
        if (low > high) return -1;
        else if (nums[middle] == target) return middle;
        else if (nums[middle] < target) return search(nums, target, middle + 1, high);
        else return search(nums, target, low, middle - 1);
    }

    public static boolean searchMatrix(int[][] matrix, int target) {
        int rowIndex = searchInsert(matrix, target, 0, matrix.length - 1);
        int found = search(matrix[rowIndex], target, 0, matrix[rowIndex].length - 1);
        return found > -1;
    }

    public static void main(String[] args){
        int[][] input = {{1}};
        boolean result = searchMatrix(input, 1);
        System.out.println(result);
    }

}
