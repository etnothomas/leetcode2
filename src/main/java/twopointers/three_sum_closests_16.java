package twopointers;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class three_sum_closests_16 {
    public static int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        long closest = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i++){
            int candidate = nums[i];
            int j = i + 1;
            int k = nums.length - 1;
            while (j < k){
                int toAdd = nums[k] + nums[j];
                if (Math.abs(target - (candidate + toAdd)) < Math.abs(target - closest)){
                    closest = candidate + toAdd;
                }
                if (toAdd + candidate > target){
                    k -= 1;
                } else {
                    j += 1;
                }
            }
        }
        return (int) closest;
    }

    public static void main(String[] args){
        int[] input = {7,8,9};
        int target = -1;
        int result = threeSumClosest(input, target);
        System.out.println(result);
    }
}
