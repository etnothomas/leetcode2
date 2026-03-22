package dynamicprogramming;

public class wiggle_subsequence_376 {
    public static int wiggleMaxLength(int[] nums) {

        int[] up = new int[nums.length + 1];
        int[] down = new int[nums.length + 1];
        down[0] = 1;
        up[0] = 1;

        for (int i = 1; i < nums.length; ++i){
            if (nums[i - 1] > nums[i]){
                down[i] = up[i-1] + 1;
                up[i] = up[i - 1];
            }
            else if (nums[i - 1] < nums[i]){
                up[i] = down[i - 1] + 1;
                down[i] = down[i - 1];
            } else {
                up[i] = up[i - 1];
                down[i] = down[i - 1];
            }
        }

        return Math.max(up[nums.length - 1], down[nums.length - 1]);
    }

    public static void main(String[] args){
        int[] input = {1,2};
        int result = wiggleMaxLength(input);
        System.out.println(result);
    }
}
