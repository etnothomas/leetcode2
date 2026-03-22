package slidingwindow;

public class minimum_size_subarray_sum_209 {

    public static int minSubArrayLen(int target, int[] nums) {
        int length = nums.length - 1;
        int substart = 0;
        int subend = 0;
        int currentSum = 0;
        int currentmax = Integer.MAX_VALUE;
        while (subend <= length){
            int candidate = nums[subend];
            if (currentSum + candidate >= target){
                currentSum = currentSum - nums[substart];
                currentmax = Math.min(currentmax, subend - substart + 1);
                if (substart == subend){
                    subend += 1;
                } else {
                    substart += 1;
                }
            }
            else {
                currentSum += nums[subend];
                subend += 1;
            }
        }
        if (currentmax == Integer.MAX_VALUE) return 0;
        else return currentmax;
    }

    public static void main(String[] args){
        int[] input = {1,4,4};
        int result = minSubArrayLen(4, input);
        System.out.println(result);
    }
}
