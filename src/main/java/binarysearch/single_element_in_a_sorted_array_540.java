package binarysearch;

public class single_element_in_a_sorted_array_540 {

    public static boolean isEven(int num){
        return num % 2 == 0;
    }

    public static int lookLeft(int[] nums, int position){
        if (position == 0) return -1;
        else return nums[position - 1];
    }

    public static int lookRight(int[] nums, int position){
        if (position == nums.length - 1) return -1;
        else return nums[position + 1];
    }

    public static int search(int[] nums, int low, int high){
        int middle = low + (high - low) / 2;
        if (low > high) return -1;
        else if (lookRight(nums, middle) != nums[middle] && lookLeft(nums, middle) != nums[middle]) return nums[middle];
        else if (isEven(middle) && lookRight(nums, middle) == nums[middle]) return search(nums, middle + 1, high);
        else if (!isEven(middle) && lookLeft(nums, middle) == nums[middle]) return search(nums, middle + 1, high);
        else return search(nums, low, middle - 1);
    }

    public static int singleNonDuplicate(int[] nums) {
        return search(nums, 0, nums.length - 1);
    }

    public static void main(String[] args){
        int[] input = {1,2,2,3,3};
        int result = singleNonDuplicate(input);
        System.out.println(result);
    }
}
