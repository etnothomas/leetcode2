package twopointers;

import java.util.Arrays;
import java.util.HashMap;

public class two_sum_1 {

    public static HashMap<Integer, Integer> map = new HashMap<>();

    public static int[] twoSum(int[] nums, int target) {
        int[] solution = {};
        for (int i = 0; i < nums.length; i++){
            int candidate = target - nums[i];
            if (map.containsKey(nums[i])) {
                solution = new int[]{map.get(nums[i]), i};
            } else {
                map.put(candidate, i);
            }
        }
        return solution;
    }

    public static void main(String[] args){
        int[] input = {-10,-1,-18,-19};
        int target = -19;
        int[] result = twoSum(input, target);
        System.out.println(Arrays.toString(result));
    }

}
