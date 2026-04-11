package prefixsum;

import java.util.HashMap;
import java.util.Stack;

public class longest_well_performing_interval_1124 {
    public static int longestWPI(int[] hours) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        int score = 0;
        int longest_interval = 0;
        for (int i = 0; i < hours.length; i++){
            if (hours[i] > 8) score += 1;
            else score -= 1;
            if (score > 0) longest_interval = i + 1;
            else if (map.containsKey(score - 1)) {
                longest_interval = Math.max(longest_interval, i - map.get(score - 1));
            }
            if (!map.containsKey(score)){
                map.put(score, i);
            }
        }
        return longest_interval;
    }

    public static void main(String[] args){
        int[] input = {3,9,9};
        int result = longestWPI(input);
        System.out.println(result);
    }
}
