package binarysearch;

public class find_minimum_in_rotated_sorted_array_153 {

    public static int search(int[] nums, int low, int high){
        int middle = low + (high - low) / 2;
        if (nums[middle] > nums[high]) return search(nums, middle + 1, high);
        else if (nums[low] > nums[high]) return search(nums, low + 1, high);
        else return low;
    }

    public static int findMin(int[] nums) {
        int index = search(nums, 0, nums.length - 1);
        return nums[index];
    }

    public static void main(String[] args){
        int[] input = {3,1,2};
        int result = findMin(input);
        System.out.println(result);
    }
}
