package binarysearch;

public class search_in_rotated_sorted_array_ii_81 {


    public static boolean search(int[] nums, int target, int low, int high){
        int middle = low + ((high - low) / 2);
        if (low > high) return false;
        else if (nums[middle] == target) return true;
        else if (nums[low] == nums[middle] && nums[middle] == nums[high]) return search(nums, target, low + 1, high -1);
        else if (nums[low] <= nums[middle]) {
            if (nums[low] <= target && nums[middle]  >= target) return search(nums, target, low, middle - 1);
            else return search(nums, target, middle + 1, high);
        }
        else {
            if (nums[middle] <= target && nums[high] >= target) return search(nums, target, middle + 1, high);
            else return search(nums, target, low, middle - 1);
        }
    }
    public static boolean search(int[] nums, int target) {
        return search(nums, target, 0, nums.length - 1);
    }

    public static void main(String[] args){
        //int[] input = {1,1,1,1,1,1,1,1,1,1,1,1,1,2,1,1,1,1,1};
        int[] input = {2,5,6,0,0,1,2};
        //int[] input = {1,0,1,1,1};
        //int[] input = {1,3};
        boolean result = search(input, 3);
        System.out.println(result);
    }
}
