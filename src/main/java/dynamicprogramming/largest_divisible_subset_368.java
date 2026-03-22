package dynamicprogramming;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class largest_divisible_subset_368 {
    public static List<Integer> largestDivisibleSubset(int[] nums) {
        int[] dp = new int[nums.length];
        int[] index = new int[nums.length];
        Arrays.fill(dp, 1);
        Arrays.fill(index, -1);
        Arrays.sort(nums);
        int max_index = 0;
        for (int i = 0; i < nums.length; i++){
            for (int j = 0; j < i; j++){
                if (nums[i] % nums[j] == 0 & dp[i] < dp[j] + 1) {
                    dp[i] = dp[j] + 1;
                    index[i] = j;
                }
            }
            if (dp[i] > max_index){
                max_index = i;
            }
        }
        ArrayList<Integer> answer = new ArrayList<>();
        while (max_index >= 0){
            answer.add(nums[max_index]);
            max_index = index[max_index];
        }
        return answer;
    }

    public static void main(String[] args){
        int[] input = {3,4,6,8,12,16,32};
        List<Integer> result = largestDivisibleSubset(input);
        System.out.println(result);
    }
}
