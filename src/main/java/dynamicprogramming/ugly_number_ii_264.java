package dynamicprogramming;

import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Set;

public class ugly_number_ii_264 {

    public static int nthUglyNumber(int n) {
        int count = 1;
        long candidate = 1;
        PriorityQueue<Long> queue = new PriorityQueue<>();
        queue.add(candidate);
        Set<Long> visited = new HashSet<>();
        while (count <= n){
            long element = queue.poll();
            long s = element * 2, m = element * 3, l = element * 5;
            if (!visited.contains(s)) queue.add(s);
            if( !visited.contains(m)) queue.add(m);
            if (!visited.contains(l)) queue.add(l);
            visited.add(s); visited.add(m); visited.add(l);
            candidate = element;
            count += 1;
        }
        return (int) candidate;
    }

    public static void main(String[] args){
        int input = 1407;
        int result = nthUglyNumber(input);
        System.out.println(result);
    }
}
