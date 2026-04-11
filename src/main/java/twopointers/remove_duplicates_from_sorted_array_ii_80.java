package twopointers;

public class remove_duplicates_from_sorted_array_ii_80 {
    public static int removeDuplicates(int[] nums) {
        int slow = 2;
        int fast = 2;
        while (fast < nums.length){
            if (nums[slow - 2] != nums[fast]){
                int temp = nums[slow];
                nums[slow] = nums[fast];
                nums[fast] = temp;
                slow++;
                fast++;
            } else {
                fast++;
            }
        }
        return slow;
    }

    public static void main(String[] args){
        int[] input = {1,1,1,2,2,3};
        int result = removeDuplicates(input);
        System.out.println(result);
    }

}
