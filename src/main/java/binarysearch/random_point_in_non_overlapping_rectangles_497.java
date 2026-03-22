package binarysearch;

import java.util.ArrayList;
import java.util.Random;

public class random_point_in_non_overlapping_rectangles_497 {

    int[][] rectangles;
    ArrayList<Integer> list = new ArrayList<>();
    int sums = 0;
    Random rnd = new Random();

    public int search(ArrayList<Integer> nums, int target, int low, int high){
        int middle = low + (high - low) / 2;
        if (low > high) return low;
        else if (nums.get(middle) == target) return middle;
        else if (nums.get(middle) < target) return search(nums, target, middle + 1, high);
        else return search(nums, target, low, middle - 1);
    }

    public random_point_in_non_overlapping_rectangles_497(int[][] rects) {
        rectangles = rects;
        for (int[] r : rects) {
            int sum = (r[2] - r[0] + 1) * (r[3] - r[1] + 1);
            sums += sum;
            list.add(sums);
        }
    }

    public int[] pick() {
        int selector = rnd.nextInt(sums) + 1;
        int index = search(list, selector, 0, rectangles.length - 1);
        int[] rect = rectangles[index];
        int left = rect[0], right = rect[2], bot = rect[1], top = rect[3];
        return new int[]{left + rnd.nextInt(right - left + 1), bot + rnd.nextInt(top - bot + 1)};
    }

}

