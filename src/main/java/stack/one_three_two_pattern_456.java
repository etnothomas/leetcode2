package stack;

import java.util.List;
import java.util.Stack;

public class one_three_two_pattern_456 {
    public static boolean find132pattern(int[] nums) {
        Stack<List<Integer>> stack = new Stack<>();
        for (int num : nums){
            if (stack.empty() || num < stack.peek().get(0)){
                stack.push(List.of(num, num));
            }
            else {
                int start = stack.peek().get(0);
                while (!stack.empty() && stack.peek().get(1) < num){
                    stack.pop();
                }
                if (!stack.empty() && stack.peek().get(0) < num && stack.peek().get(1) > num){
                    return true;
                }
                else {
                    stack.push(List.of(start, num));
                }
            }
        }
        return false;
    }

    public static void main(String[] args){
        int[] input = {-1,3,2,0};
        boolean result = find132pattern(input);
        System.out.println(result);
    }
}
