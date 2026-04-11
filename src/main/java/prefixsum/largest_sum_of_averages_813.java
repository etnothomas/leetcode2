package prefixsum;

import java.util.HashMap;

public class largest_sum_of_averages_813 {

    static double[][] dp = new double[100][100];
    public static int[] prefixSum(int[] nums){
        int[] prefix = new int[nums.length + 1];
        for (int i = 0; i < nums.length; i++){
            prefix[i + 1] = nums[i] + prefix[i];
        }
        return prefix;
    }

    public static double findAverage(int[] prefixes, int k, int start ){
        if (k == 0) {
            return 0.0;
        }
        else if (dp[start][k] != 0) return dp[start][k];
        else {
            double max = Integer.MIN_VALUE;
            for (int i = start + 1; i < prefixes.length; ++i){
                    double avg = (double) (prefixes[i] - prefixes[start]) / (i - start);
                    max = Math.max(max, avg + findAverage(prefixes, k - 1, i));
            }
            dp[start][k] = max;
            return max;
        }
    }

    public static double largestSumOfAverages(int[] nums, int k) {
        int[] prefixes = prefixSum(nums);
        return findAverage(prefixes, k, 0);
    }

    public static void main(String[] args){
        int[] input = {1,2,3,4,5,6,7};
        int k = 4;
        double result = largestSumOfAverages(input, k);
        System.out.println(result);
    }
}
