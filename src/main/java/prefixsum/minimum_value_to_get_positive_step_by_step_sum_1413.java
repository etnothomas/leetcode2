package prefixsum;

public class minimum_value_to_get_positive_step_by_step_sum_1413 {
    public static int minStartValue(int[] nums) {
        int minimumValue = 0;
        int currentSum = 0;
        for (int num : nums){
            currentSum += num;
            minimumValue = Math.min(minimumValue, currentSum);
        }
        return Math.abs(minimumValue - 1);
    }
}
