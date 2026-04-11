package prefixsum;

import java.util.Arrays;

public class coorporate_flight_bookings_1109 {

    public static int[] prefixSum(int[] nums){
        int[] result = new int[nums.length + 1];
        for (int i = 0; i < nums.length; i++){
            result[i + 1] = nums[i] + result[i];
        }
        return result;
    }

    public static int[] corpFlightBookings(int[][] bookings, int n) {
        int[] diffArray = new int[n + 1];
        for (int[] booking : bookings) {
            int first = booking[0];
            int last = booking[1];
            int reservations = booking[2];
            diffArray[first - 1] += reservations;
            diffArray[last] -= reservations;
        }
        int[] pfs = prefixSum(diffArray);
        return Arrays.copyOfRange(pfs, 1, pfs.length - 1);
    }

    public static void main(String[] args){
        int[][] input = {{1,2,10},{2,3,20},{2,5,25}};
        int n = 5;
        int[] result = corpFlightBookings(input, n);
        System.out.println(Arrays.toString(result));
    }

}
