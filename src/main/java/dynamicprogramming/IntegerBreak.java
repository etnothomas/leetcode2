package dynamicprogramming;

public class IntegerBreak {

    public static int breakdown(int n, int index){
        if (n == 0 || index == 0){
            return 1;
        } else if (index > n){
            return breakdown(n, index - 1);
        } else {
            return Math.max(index * breakdown(n - index, index), breakdown(n, index - 1));
        }
    }
    public static int integerBreak(int n) {
        return breakdown(n, n - 1);
    }

    public static void main(String[] args){
        int input = 10;
        int result = integerBreak(10);
        System.out.println(result);
    }
}
