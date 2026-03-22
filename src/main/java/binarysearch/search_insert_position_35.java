package binarysearch;

public class search_insert_position_35 {

    public static int searchInsert(int[] nums, int target, int low, int high){
        int middle = low + ((high - low)/2);
        if (high < low) return low;
        else if (target == nums[middle]) return middle;
        else if (target > nums[middle]) return searchInsert(nums, target, middle + 1, high);
        else return searchInsert(nums, target, low, high - 1);
    }
    public static int searchInsert(int[] nums, int target) {
        return searchInsert(nums, target, 0, nums.length - 1);
    }

    public static void main(String[] args){
        int[] input = {1, 2, 3, 4, 9, 10, 11, 12};
        int result = searchInsert(input, 3);
        System.out.println(result);
    }
}
