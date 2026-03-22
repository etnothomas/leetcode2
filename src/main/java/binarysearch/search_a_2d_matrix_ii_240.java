package binarysearch;

public class search_a_2d_matrix_ii_240 {

    public static boolean search(int[][] matrix, int target, int row, int col){
        if (row >= matrix.length) return false;
        else if (col < 0) return false;
        else if (matrix[row][col] == target) return true;
        else if (matrix[row][col] < target) return search(matrix, target, row + 1, col);
        else return search(matrix, target, row, col - 1);
    }


    public static boolean searchMatrix(int[][] matrix, int target) {
        return search(matrix, target, 0, matrix[0].length - 1);
    }

    public static void main(String[] args){
       int[][] matrix = {{1,4,7,11,15},{2,5,8,12,19},{3,6,9,16,22},{10,13,14,17,24},{18,21,23,26,30}};
       boolean result = searchMatrix(matrix, 20);
       System.out.println(result);
    }
}
