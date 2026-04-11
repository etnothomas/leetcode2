package twopointers;

public class container_with_most_water_11 {
    public static int maxArea(int[] height) {
        int start = 0;
        int end = height.length - 1;
        int maxSquare = 0;
        while (start < end){
            int square = Math.min(height[start], height[end]) * (end - start);
            maxSquare = Math.max(maxSquare, square);
            if (height[start] < height[end]){
                start += 1;
            } else {
                end -= 1;
            }
        }
        return maxSquare;
    }

    public static void main(String[] args){
       int[] input = {1,8,6,2,5,4,8,3,7};
       int result = maxArea(input);
       System.out.println(result);
    }

}
