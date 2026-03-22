package dynamicprogramming;

import scala.Int;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.PriorityQueue;

public class super_ugly_number_313 {
    public static int nthSuperUglyNumber(int n, int[] primes) {
        long[] dp = new long[n];
        int[] idx = new int[primes.length];
        long[] values = new long[primes.length];
        Arrays.fill(values, 1L);

        long next = 1L;
        for (int i = 0; i < n; i++){
            dp[i] = next;
            next = Integer.MAX_VALUE;
            for (int j = 0; j < primes.length; j++){
                if (dp[i] == values[j]) values[j] = dp[idx[j]++] * primes[j];
                next = Math.min(next, values[j]);
            }
        }
        return (int) dp[n - 1];
    }

    public static void main(String[] args){
        int[] primes = {2,7,13,19};
        int n = 12;
        int result = nthSuperUglyNumber(n, primes);
        System.out.println(result);
    }
}
