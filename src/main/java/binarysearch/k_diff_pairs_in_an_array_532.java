package binarysearch;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class k_diff_pairs_in_an_array_532 {

    public static int search(int[] nums, int target, int low, int high){
        int middle = low + (high - low) / 2;
        if (low > high) return -1;
        else if (nums[middle] == target) return middle;
        else if (nums[middle] < target) return search(nums, target, middle + 1, high);
        else return search(nums, target, low, middle - 1);
    }


    public static int findPairs(int[] nums, int k) {
        HashSet<List<Integer>> pairs = new HashSet<>();
        int index = 0;
        Arrays.sort(nums);
        while (index < nums.length){
            int head = nums[index];
            int pairIndex = search(nums, k + head, index + 1, nums.length - 1);
            if (pairIndex > -1) {
                List<Integer> pair = List.of(head, nums[pairIndex]);
                pairs.add(pair);
            }
            index += 1;
        }
        return pairs.size();
    }

    public static void main(String[] args){
        int[] input = {1,3,1,5,4};
        int k = 0;
        int result = findPairs(input, k);
        System.out.println(result);
    }
}
