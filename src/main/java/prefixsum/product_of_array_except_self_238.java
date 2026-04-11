package prefixsum;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class product_of_array_except_self_238 {

    public static int[] fixSum(int[] nums){
        int[] fix = new int[nums.length + 1];
        Arrays.fill(fix, 1);
        for (int i = 0; i < nums.length; i++){
            fix[i + 1] = fix[i]*nums[i];
        }
        return fix;
    }

    public static int[] reverse(int[] array) {
        return IntStream.rangeClosed(1, array.length)
                .map(i -> array[array.length - i])
                .toArray();
    }

    public static int[] productExceptSelf(int[] nums) {

        int[] prefix = Arrays.copyOfRange(fixSum(nums), 0, nums.length) ;
        int[] reversed = reverse(nums);
        int[] postfix = Arrays.copyOfRange(reverse(fixSum(reversed)), 1, nums.length + 1);
        int[] result = new int[nums.length];
        for (int i = 0; i < nums.length; i++){
            result[i] = prefix[i] * postfix[i];
        }
        return result;
    }

    public static void main(String[] args){
        int[] input = {1,2,3,4};
        int[] result = productExceptSelf(input);
        System.out.println(Arrays.toString(result));
    }


}
