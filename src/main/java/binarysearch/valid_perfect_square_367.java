package binarysearch;

public class valid_perfect_square_367 {

    public static boolean square(int num, Long low, Long high){
        long middle = low + (high - low) / 2;
        if (low > high) return false;
        else if (middle * middle == num) return true;
        else if (middle*middle < num) return square(num, middle + 1, high);
        else return square(num, low, middle - 1);
    }
    public static boolean isPerfectSquare(int num) {
        return square(num, 0L, (long) num);
    }

    public static void main(String[] args){
        int input = 10000;
        boolean result = isPerfectSquare(input);
        System.out.println(result);
    }
}
