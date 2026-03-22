package dynamicprogramming;

public class count_numbers_with_unique_digits_357 {

    public static int calculateUniqueDigits(int count, int multiplyer){
        if (count == 0) return 1;
        else if (count == 1) return 9 * calculateUniqueDigits(0, multiplyer - 1);
        else return multiplyer * calculateUniqueDigits(count - 1, multiplyer - 1);
    }
    public static int countNumbersWithUniqueDigits(int n) {
        if (n == 0) return 1;
        else if (n == 1) return 10;
        else {
            int current = calculateUniqueDigits(n, 9);
            return countNumbersWithUniqueDigits(n - 1) + current;
        }
    }

    public static void main(String[] args){
        int input = 0;
        int result = countNumbersWithUniqueDigits(input);
        System.out.println(result);
    }
}
