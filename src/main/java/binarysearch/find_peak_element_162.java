package binarysearch;

public class find_peak_element_162 {

    public static boolean isPeak(int[] nums, int middle){
        if (middle <= 0) return false;
        else if (middle >= nums.length - 1 && nums[middle] > nums[middle - 1]) return true;
        else if (middle >= nums.length - 1 && nums[middle] < nums[middle - 1]) return false;
        else return nums[middle - 1] < nums[middle] && nums[middle] > nums[middle + 1];
    }

    public static boolean moveLeft(int[] nums, int left){
        if (left > nums.length - 1) return false;
        else if (left < 0) return false;
        else return nums[left] > nums[left - 1];
    }

    public static boolean moveRight(int[] nums, int right){
        if (right > nums.length - 1) return false;
        else if (right < 0) return false;
        else return nums[right] > nums[right + 1];
    }

    public static int search(int[] nums, int low, int high){
        int middle = low + (high - low) / 2;
        if (isPeak(nums, middle)) return middle;
        else if (moveLeft(nums, middle + 1)) return search(nums, middle + 1, high);
        else if (moveRight(nums, middle - 1)) return search(nums, low, middle - 1);
        else return low;
    }


    public static int findPeakElement(int[] nums) {
        return search(nums, 0, nums.length - 1);
    }

    public static void main(String[] args){
        int[] input = {2,1};
        int result = findPeakElement(input);
        System.out.println(result);
    }
}
