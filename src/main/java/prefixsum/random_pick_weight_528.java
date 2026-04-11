package prefixsum;

import java.util.Random;

public class random_pick_weight_528 {

    private int[] prefixSum(int[] nums){
        int[] prefixes = new int[nums.length + 1];
        for (int i = 0; i < nums.length; i++){
            prefixes[i + 1] = prefixes[i] + nums[i];
        }
        return prefixes;
    }

    private int search(int[] nums, int target, int low, int high){
        int middle = (high - low) / 2 + low;
        if (low > high) return low;
        else if (nums[middle] == target) return middle;
        else if (nums[middle] > target) return search(nums, target, low, middle - 1);
        else return search(nums, target, middle + 1, high);
    }

    int[] prefixes;
    Random r;
    int min;
    int max;
    public random_pick_weight_528(int[] w) {
        prefixes = prefixSum(w);
        r = new Random();
        min = prefixes[0];
        max = prefixes[prefixes.length - 1];
    }

    public int pickIndex() {
        int picked = r.nextInt(min, max);
        return search(prefixes, picked, 0, prefixes.length - 1);
    }
}
