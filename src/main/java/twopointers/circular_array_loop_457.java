package twopointers;

public class circular_array_loop_457 {

    public static int next(int index, int[] nums){
        int next = (index + nums[index]) % nums.length;
        if (next < 0)  next += nums.length;
        return next;
    }
    public static boolean circularArrayLoop(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int slow = i;
            int fast = i;
            boolean forward = nums[i] > 0;
            while (true) {
                slow = next(slow, nums);
                if (nums[slow] > 0 != forward) break;
                fast = next(fast, nums);
                if (nums[fast] > 0 != forward) break;
                fast = next(fast, nums);
                if (nums[fast] > 0 != forward) break;
                if (slow == fast) {
                    if (slow == next(slow, nums)) break;
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String[] args){
        int[] input = {1,1,1,1,1,1,1,1,1,-5};
        boolean result = circularArrayLoop(input);
        System.out.println(result);
    }
}
