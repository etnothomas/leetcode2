package prefixsum;

import java.util.HashMap;
import java.util.List;

public class contiguous_array_525 {

    public static int[] prefixSum(int[] nums){
        int[] prefix = new int[nums.length + 1];
        for (int i = 0; i < nums.length; i++){
            if (nums[i] == 0){
                prefix[i + 1] = prefix[i] - 1;
            } else {
                prefix[i + 1] = prefix[i] + 1;
            }
        }
        return prefix;
    }
    public static int findMaxLength(int[] nums) {
        int maxLength = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        int[] prefixes = prefixSum(nums);
        for (int i = 0; i < prefixes.length; i++){
            if (map.containsKey(prefixes[i])){
                int size = i - map.get(prefixes[i]);
                maxLength = Math.max(maxLength, size);
            } else {
                map.put(prefixes[i], i);
            }
        }
        return maxLength;
    }

    public static void main(String[] args){
        int[] input = {0,1,0};
        int result = findMaxLength(input);
        System.out.println(result);
    }

}
