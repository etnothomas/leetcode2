package binarysearch;

import java.util.Arrays;

public class missing_number_268 {
    public static int missingNumber(int[] nums) {
        int n = nums.length;
        int shouldbe = n * (n + 1) / 2;
        int actual = Arrays.stream(nums).sum();
        return shouldbe - actual;
    }

    public static void main(String[] args){
        int[] input = {0,1};
        int result = missingNumber(input);
        System.out.println(result);
    }
}
