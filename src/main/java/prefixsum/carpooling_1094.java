package prefixsum;

public class carpooling_1094 {

    public static boolean checkPrefixSum(int[] nums, int capacity){
        int[] result = new int[nums.length + 1];
        for (int i = 0; i < nums.length; i++){
            result[i + 1] = nums[i] + result[i];
            if (result[i + 1] > capacity) {
                return false;
            }
        }
        return true;
    }

    public static boolean carPooling(int[][] trips, int capacity) {
        int[] diffArray = new int[1000 + 1];
        for (int[] trip : trips){
            int passengers = trip[0];
            int from = trip[1];
            int to = trip[2];
            diffArray[from] += passengers;
            diffArray[to] -= passengers;
        }
        return checkPrefixSum(diffArray, capacity);
    }

    public static void main(String[] args){
        int[][] input = {{2,1,5},{3,5,7}};
        int capacity = 2;
        boolean result = carPooling(input, capacity);
        System.out.println(result);
    }
}
