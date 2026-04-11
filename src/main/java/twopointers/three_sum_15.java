package twopointers;

import java.util.*;

public class three_sum_15 {
    public static List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        Set<List<Integer>> result = new HashSet<>();
        for (int i = 0; i < nums.length; i++){
            int candidate = nums[i];
            int j = i + 1;
            int k = nums.length - 1;
            while (j < k){
                int toAdd = nums[k] + nums[j];
                if (toAdd + candidate == 0){
                    result.add(List.of(candidate, nums[j], nums[k]));
                }
                if (toAdd + candidate > 0){
                    k -= 1;
                } else {
                    j += 1;
                }
            }
        }
        return result.stream().toList();
    }

    public static void main(String[] args){
        int[] input = {-1,0,1,2,-1,-4};
        List<List<Integer>> result = threeSum(input);
        System.out.println(result);
    }
}
