package binarysearch;

import java.util.*;

public class intersection_of_two_arrays_349 {

    public static int search(int[] nums, int target, int low, int high){
        int middle = low + (high - low) / 2;
        if (low > high) return -1;
        else if (nums[middle] == target) return middle;
        else if (nums[middle] < target) return search(nums, target, middle + 1, high);
        else return search(nums, target, low, middle - 1);
    }

    public static int[] findIntersection(int[] nums1, int[] nums2){
        Set<Integer> result = new HashSet<>();
        int index = 0;
        while(index < nums2.length){
            int found = search(nums1, nums2[index], 0, nums1.length-1);
            if (found == -1) {
                index += 1;
            } else {
                result.add(nums2[index]);
                index += 1;
            }
        }
        return result.stream().mapToInt(i -> i).toArray();
    }

    public static int[] intersection(int[] nums1, int[] nums2) {
        return findIntersection(Arrays.stream(nums1).sorted().toArray(), nums2);
    }

    public static void main(String[] args){
        int[] input1 = {1,2};
        int[] input2 = {1, 1};
        int[] result = intersection(input1, input2);
        System.out.println(Arrays.toString(result));
    }
}
