package dynamicprogramming;

public class longest_palindrome_substring_5 {
    public static String longestPalindrome(String s) {
        int length = s.length();
        int start = 0;
        int maxLength = 1;
        boolean[][] dp = new boolean[length][length];

        // populate diagonals
        for (int i = 0; i < length; i++){
            dp[i][i] = true;
        }

        // populate size two palindromes (same character)
        for (int i = 0; i < length - 1; i++){
            if (s.charAt(i) == s.charAt(i + 1)){
                dp[i][i + 1] = true;
                if (maxLength < 2){
                    start = i;
                    maxLength = 2;
                }
            }
        }

        // check for palindromes of length 3
        for (int len = 3; len <= length; ++len){
            for (int i = 0; i < length - len + 1; ++i){
                int j = i + len - 1;
                if (dp[i + 1][j - 1] && s.charAt(i) == s.charAt(j)){
                    dp[i][j] = true;
                    if (len > maxLength){
                        start = i;
                        maxLength = len;
                    }
                }
            }
        }

        return s.substring(start, start + maxLength);
    }

    public static void main(String[] args){
        String input = "cdefg";
        String result = longestPalindrome(input);
        System.out.println(result);
    }
}
