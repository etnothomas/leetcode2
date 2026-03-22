package dynamicprogramming;

public class guess_number_higher_or_lower_ii_375 {
    public static int getMoneyAmount(int n) {
        int[][] dp = new int[n + 1][n + 1];
        for (int len = 2; len <= n; ++len){
            for (int i = 1; i <= n - len + 1; ++i){
                int minres = Integer.MAX_VALUE;
                for (int pivot = i; pivot < i + len - 1; ++pivot){
                    int result = Math.max(dp[i][pivot - 1], dp[pivot + 1][i + len - 1]) + pivot;
                    minres = Math.min(result, minres);
                }
                dp[i][i + len - 1] = minres;
            }
        }
        return dp[1][n];
    }

    public static void main(String[] args){
        int input = 10;
        int result = getMoneyAmount(input);
        System.out.println(result);
    }
}
