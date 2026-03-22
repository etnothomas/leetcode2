package binarysearch;

import java.util.Arrays;

public class longest_increasing_subsequence_300 {

    public static int search(int[] nums, int target, int low, int high){
        int middle = low + (high - low) / 2;
        if (low > high) return low;
        else if (nums[middle] == target) return middle;
        else if (nums[middle] < target) return search(nums, target, middle + 1, high);
        else return search(nums, target, low, middle - 1);
    }

    public static int lengthOfLIS(int[] nums) {
        int[] dp = {Integer.MIN_VALUE};
        int index = 0;
        while (index < nums.length){
            int placement = search(dp, nums[index], 0, dp.length - 1);
            if (dp[dp.length - 1] < nums[index]){
                dp = Arrays.copyOf(dp, dp.length + 1);
                dp[dp.length - 1] = nums[index];
                index += 1;
            } else {
                dp[placement] = nums[index];
                index += 1;
            }
        }
        return dp.length - 1;
    }

    public static void main(String[] args){
        int[] input = {0,1,0,3,2,3};
        int result = lengthOfLIS(input);
        System.out.println(result);
    }

}
