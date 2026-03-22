package dynamicprogramming;

import java.util.ArrayList;
import java.util.List;

public class different_ways_to_add_parentheses_241 {

    public static List<Integer> diffWaysToCompute(String expression) {
        ArrayList<Integer> result = new ArrayList<Integer>();
        List<Character> operations =  List.of('-', '+', '*');
        for (int i = 0; i < expression.length(); i++){
            if (operations.contains(expression.charAt(i))){
                List<Integer> result1 = diffWaysToCompute(expression.substring(0, i));
                List<Integer> result2 = diffWaysToCompute(expression.substring(i+1));
                for (Integer res1 : result1){
                    for (Integer res2 : result2){
                        int r = switch (expression.charAt(i)) {
                            case '-' -> res1 - res2;
                            case '+' -> res1 + res2;
                            case '*' -> res1 * res2;
                            default -> 0;
                        };
                        result.add(r);
                    }
                }
            }
        }
        if (result.isEmpty()){
            result.add(Integer.valueOf(expression));
        }
        return result;
    }

    public static void main(String[] args){
        List<Character> operations =  List.of('-', '+', '*');
        String input = "2-1-1";
        List<Integer> result = diffWaysToCompute(input);
        System.out.println(result);
    }
}
