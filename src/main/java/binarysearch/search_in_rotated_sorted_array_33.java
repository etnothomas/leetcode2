package binarysearch;

public class search_in_rotated_sorted_array_33 {

    public static int findMin(int[] nums, int low, int high){
        int middle = low + ((high - low) / 2);
        if (nums[middle] > nums[high]) return findMin(nums, middle + 1, high);
        else if (nums[low] > nums[high]) return findMin(nums, low + 1, high);
        else return low;
    }

    public static int search(int[] nums, int target, int low, int high){
        int middle = low + ((high - low) / 2);
        if (low > high) return -1;
        else if (nums[middle] == target) return middle;
        else if (nums[middle] > target) return search(nums, target, low, middle - 1);
        else return search(nums, target, middle + 1, high);
    }
    public static int search(int[] nums, int target) {
        int minIndex = findMin(nums, 0, nums.length - 1);
        if(nums[minIndex] == target) return minIndex;
        else if(nums[0] > target) return search(nums, target, minIndex, nums.length - 1);
        else if (minIndex == 0) return search(nums, target, 0, nums.length - 1);
        else return search(nums, target, 0, minIndex);
    }

    public static void main(String[] args){
        int[] input = {3,4,5,6,0,1,2,3};
        int result = search(input, 2);
        System.out.println(result);
    }
}
