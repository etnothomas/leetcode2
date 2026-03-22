package dynamicprogramming;

import java.util.HashMap;

public class integer_replacement_397 {

    public static HashMap<Long, Integer> dp = new HashMap<>();
    public static int search(long n){
        if (n == 1) return 0;
        else if (dp.containsKey(n)) return dp.get(n);
        else if (n % 2 == 0) {
            int res = 1 + search(n / 2);
            dp.put(n, res);
        }
        else {
            int res = 1 + Math.min(search(n + 1), search(n - 1));
            dp.put(n, res);
        }
        return dp.get(n);
    }
    public static int integerReplacement(int n) {
        return search(n);
    }

    public static void main(String[] args){
        int input = 10000;
        int result = integerReplacement(input);
        System.out.println(result);
    }
}
