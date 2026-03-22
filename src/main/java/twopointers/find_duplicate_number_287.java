package twopointers;

import java.util.Objects;

public class find_duplicate_number_287 {

    public static int detectCycle(int[] nums, int slow, int fast){
        if (slow == fast) return slow;
        else return detectCycle(nums, nums[slow], nums[nums[fast]]);
    }

    public static int getCycleStart(int[] nums, int slow, int fast){
        if (slow == fast) return slow;
        else return getCycleStart(nums, nums[slow], nums[fast]);
    }

    public static int findDuplicate(int[] nums) {
         return getCycleStart(
                 nums,
                detectCycle(nums, nums[nums[0]], nums[nums[nums[0]]]),
                 nums[0]
         );
    }

    public static void main(String[] args){
        int[] input = {3,1,3,4,2};
        int result = findDuplicate(input);
        System.out.println(result);
    }
}
