package binarysearch;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class find_right_interval_436 {

    public static int search(List<List<Integer>> starts, int target, int low, int high, int candidate){
       int middle = low + (high - low) / 2;
       if (low > high) return candidate;
       else if (starts.get(middle).get(0) < target) return search(starts, target, middle + 1, high, candidate);
       else return search(starts, target, low, middle - 1, starts.get(middle).get(1));
    }

    public static int[] findRightInterval(int[][] intervals) {
        int index = 0;
        List<List<Integer>> starts = new ArrayList<>();
        ArrayList<Integer> result = new ArrayList<>();
        for (int[] interval : intervals){
            starts.add(new ArrayList<>(List.of(interval[0], index)));
            index += 1;
        }
        // sort by start value
        List<List<Integer>> sorted = starts.stream().sorted(Comparator.comparingInt(o -> o.get(0))).toList();

        for (int[] interval : intervals){
            int found = search(sorted, interval[1], 0, sorted.size() - 1, -1);
            result.add(found);
        }

        return result.stream().mapToInt(i -> i).toArray();
    }

    public static void main(String[] args){
        int[][] input = {{4,5}, {2,3},{1,2}};
        int[] result = findRightInterval(input);
        System.out.println(Arrays.toString(result));
    }

}

