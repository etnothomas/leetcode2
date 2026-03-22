package binarysearch;

import java.util.Arrays;

public class two_sum_ii_sorted_array_167 {

    public static int search(int[] nums, int target, int low, int high){
        int middle = low + (high - low) / 2;
        if (low > high) return -1;
        else if (nums[middle] == target) return middle;
        else if (nums[middle] < target) return search(nums, target, middle + 1, high);
        else return search(nums, target, low, middle - 1);
    }

    public static int[] twoSum(int[] numbers, int target) {
        int i = 0;
        int len = numbers.length - 1;
        int[] result = {};
        while (i < len){
            int current = numbers[i];
            int searchResult = search(numbers, target - current, i + 1, len);
            if (searchResult == -1) i += 1;
            else {
                result = new int[] {i+1, searchResult+1};
                i = len;
            };
        }
        return result;
    }

    public static void main(String[] args){
        int[] input = {-1,0};
        int[] result = twoSum(input, -1);
        System.out.println(Arrays.toString(result));
    }
}
