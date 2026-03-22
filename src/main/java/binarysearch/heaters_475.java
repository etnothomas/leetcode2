package binarysearch;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class heaters_475 {

    public static int search(List<Integer> nums, int target, int low, int high, int closest){
        int middle = low + (high - low) / 2;
        int nextClosest = Math.min(closest, Math.abs(target - nums.get(middle)));
        if (low >= high) return nextClosest;
        else if (nums.get(middle) == target) return 0;
        else if (nums.get(middle) < target) return search(nums, target, middle + 1, high, nextClosest);
        else return search(nums, target, low, middle - 1, nextClosest);
    }

    public static List<Integer> findAllRadiusses(List<Integer> houses, List<Integer> heaters, List<Integer> radiusses){
        if (houses.isEmpty()) return radiusses;
        else {
            int heater = search(heaters, houses.get(0), 0, heaters.size() - 1, Integer.MAX_VALUE);
            houses.remove(0);
            radiusses.add(heater);
            return findAllRadiusses(houses, heaters, radiusses);
        }
    }

    public static int findRadius(int[] houses, int[] heaters) {
        Arrays.sort(heaters);
        ArrayList<Integer> heat = new ArrayList<>(Arrays.stream(heaters).boxed().toList());
        ArrayList<Integer> house = new ArrayList<>(Arrays.stream(houses).boxed().toList());
        List<Integer> radiusses = findAllRadiusses(house, heat, new ArrayList<>());
        return Collections.max(radiusses);
    }

    public static void main(String[] args){
        int[] houses = {282475249,622650073,984943658,144108930,470211272,101027544,457850878,458777923};
        int[] heaters = {823564440,115438165,784484492,74243042,114807987,137522503,441282327,16531729,823378840,143542612};
        int result = findRadius(houses, heaters);
        System.out.println(result);
    }
}
