package dynamicprogramming;

import java.util.Arrays;
import java.util.Random;
import java.util.stream.IntStream;

public class jump_game_55 {

    public static boolean canJumpWithMemo(int[] nums, int position, int[] memo){
        if (memo[position] == 1) return true;
        else if (position >= nums.length - 1) return true;
        else if (memo[position] == 0) return false;
        else {
            boolean res = false;
            for(int i = 1; i <= nums[position]; i++){
                res = res || canJumpWithMemo(nums, position + i, memo);
                memo[position] = res?1:0;
            }
            return memo[position] == 1;
        }
    }

    public static boolean canJump(int[] nums, int position){
        if (position == nums.length - 1) return true;
        else if (nums[position] == 0) return false;
        else {
            boolean res = false;
            for (int i = 1; i <= nums[position]; i++){
                res = res || canJump(nums, position + i);
            }
            return res;
        }
    }
    public static boolean canJump(int[] nums) {
        int[] memo = new int[nums.length];
        Arrays.fill(memo, -1);
        return canJumpWithMemo(nums, 0, memo);
    }

    public static void main(String[] args){
        int[] input = IntStream.generate(() -> new Random().nextInt(0,5)).limit(100).toArray();
        int[] memo = new int[input.length];
        Arrays.fill(memo, -1);
        long startTime1 = System.nanoTime();
        boolean result1 = canJump(input, 0);
        long endTime1 = System.nanoTime();
        long duration1 = (endTime1 - startTime1);
        long startTime2 = System.nanoTime();
        boolean result2 = canJumpWithMemo(input, 0, memo);
        long endTime2 = System.nanoTime();
        long duration2 = (endTime2 - startTime2);
        System.out.println("result1: " + result1 + ", time: " + duration1);
        System.out.println("result2: " + result2 + ", time: " + duration2);
        System.out.println("Improvement factor: " + (duration1 / duration2));

    }
}
