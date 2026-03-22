package dynamicprogramming;

import java.util.Vector;

public class maximal_square_221 {

    public static int maximalSquare(char[][] matrix) {
        int rows = matrix.length;
        int columns = matrix[0].length;
        int maxSquare = 0;
        int[][] dp = new int[rows + 1][columns + 1];
        for (int i = 1; i <= rows; i++){
            for (int j = 1; j <= columns; j++){
                if (matrix[i-1][j-1] == '1'){
                  dp[i][j] = Math.min(Math.min(dp[i - 1][j - 1], dp[i - 1][j]), dp[i][j - 1]) + 1;
                  maxSquare = Math.max(maxSquare, dp[i][j]);
                }
            }
        }
        return maxSquare*maxSquare;
    }

    public static void main(String[] args){
        char[][] input = {
                {'1','0','1','0','0'},
                {'1','0','1','1','1'},
                {'1','1','1','1','1'},
                {'1','0','0','1','0'}
        };
        int result = maximalSquare(input);
        System.out.println(result);
    }

}
