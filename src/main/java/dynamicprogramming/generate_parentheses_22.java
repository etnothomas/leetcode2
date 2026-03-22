package dynamicprogramming;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class generate_parentheses_22 {

    public static List<String> find(int n, int left, int right, String result){
        if (left > right) return new ArrayList<>();
        else if (right < 0 || left < 0) return new ArrayList<>();
        else if (n == 0) return new ArrayList<>(List.of(result));
        else {
            List<String> leftResult = find(n - 1, left - 1, right, result + "(");
            List<String> rightResult = find(n - 1, left, right - 1, result + ")");
            leftResult.addAll(rightResult);
            return leftResult;
        }
    }
    public static List<String> generateParenthesis(int n) {
        return find(n*2, n, n, "");
    }

    public static void main(String[] args){
        int input = 5;
        List<String> result = generateParenthesis(input);
        System.out.println(result);
    }
}
