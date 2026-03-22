package binarysearch;


public class binary_search_704 {

    public static int search(int[] nums, int target, int low, int high) {
        int middle = low + ((high - low) / 2);
        if (high < low) return -1;
        else if (target == nums[middle]) {
            return middle;
        }
        else if (target > nums[middle]){
            return search(nums, target, middle + 1, high);
        }
        else {
            return search(nums, target, 0, middle - 1);
        }
    }

    public static int search(int[] nums, int target){
        return search(nums, target, 0, nums.length-1);
    }

    public static void main(String[] args){
        int[] input = {};
        int result = search(input, 6);
        System.out.println(result);
    }
}


