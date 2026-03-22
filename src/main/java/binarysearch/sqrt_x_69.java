package binarysearch;

import scala.Int;

public class sqrt_x_69 {

    public static int mySqrt(int ans, int x, int low, int high){
        int middle = low + ((high - low) / 2);
        if (high < low) return ans;
        else if (middle * middle == x) return middle;
        else if ((long) middle * (long) middle < x) return mySqrt(middle, x, middle + 1, high);
        else return mySqrt(ans, x, low, middle - 1);

    }

    public static int mySqrt(int x) {
        if (x < 2) return x;
        else return mySqrt(0, x, 0, x);
    }

    public static void main(String[] args){
        int result = mySqrt(2147395599);
        System.out.println(result);
    }
}
