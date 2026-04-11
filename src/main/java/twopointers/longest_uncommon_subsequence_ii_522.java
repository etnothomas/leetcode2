package twopointers;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;

public class longest_uncommon_subsequence_ii_522 {

    public static boolean isSubsequence(String s1, String s2){
        int i = 0;
        int j = 0;
        while (i < s1.length() && j < s2.length()){
            if(s1.charAt(i) == s2.charAt(j)) i++;
            j++;
        }
        return i == s1.length();
    }

    public static int findLUSlength(String[] strs) {
        Arrays.sort(strs, new Comparator<String>(){
            @Override
            public int compare(String s1, String s2) {
                return s1.length() - s2.length();
            }
        });
        int longest = -1;
        for (int i = 0; i < strs.length ; i++){
            boolean isUnique = true;
            for (int j = 0; j < strs.length; j++){
                if (i != j) isUnique = isUnique && !isSubsequence(strs[i], strs[j]);
            }
            if (isUnique) longest = Math.max(longest, strs[i].length());
        }
        return longest;
    }

    public static void main(String[] args){
        String[] input = {"aaa","aaa","aa","bbbb"};
        int result = findLUSlength(input);
        System.out.println(result);
    }
}
