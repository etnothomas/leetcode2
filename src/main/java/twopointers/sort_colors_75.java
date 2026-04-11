package twopointers;

import java.util.Arrays;

public class sort_colors_75 {
    public static void sortColors(int[] nums) {
        int low = 0;
        int high = nums.length - 1;
        int iteration = 0;
        while (iteration <= high){
            if (nums[iteration] == 0){
                int temp = nums[low];
                nums[low] = 0;
                nums[iteration] = temp;
                low++;
                iteration = low;
            }
            else if (nums[iteration] == 2){
                int temp = nums[high];
                nums[high] = 2;
                nums[iteration] = temp;
                high--;
            } else {
                iteration++;
            }
        }
    }

    public static void main(String[] args){
        int[] input = {0,2,1};
        sortColors(input);
        System.out.println(Arrays.toString(input));
    }
}
