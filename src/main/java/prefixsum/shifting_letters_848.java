package prefixsum;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class shifting_letters_848 {

    static char[] alphabet = "abcdefghijklmnopqrstuvwxyz".toCharArray();

    public static List<Long> prefixSum(int[] nums){
        List<Long> list = new ArrayList<>(Arrays.stream(nums).boxed().mapToLong(i -> i).boxed().toList());
        Collections.reverse(list);
        long[] prefixes = new long[list.size() + 1];
        for (int i = 0; i < list.size(); i++){
            prefixes[i + 1] = prefixes[i] + list.get(i);
        }
        List<Long> result = new ArrayList<>(Arrays.stream(prefixes).boxed().toList());
        Collections.reverse(result);
        return result;
    }

    public static char shift(char c, long shifts){
        int orgIndex = Arrays.binarySearch(alphabet, c);
        long toShift = shifts % 26;
        return alphabet[(int) (orgIndex + toShift) % 26];
    }
    public static String shiftingLetters(String s, int[] shifts) {
        List<Long> prefixes = prefixSum(shifts);
        StringBuilder newS = new StringBuilder();
        for (int i = 0; i < prefixes.size() - 1; i++){
            char newChar = shift(s.charAt(i), prefixes.get(i));
            newS.append(newChar);
        }
        return newS.toString();
    }

    public static void main(String[] args){
        String input = "abc";
        int[] shifts = {505870226,437526072,266740649,224336793,532917782,311122363,567754492,595798950,81520022,684110326,137742843,275267355,856903962,148291585,919054234,467541837,622939912,116899933,983296461,536563513};
        String result = shiftingLetters(input, shifts);
        System.out.println(result);
    }
}
