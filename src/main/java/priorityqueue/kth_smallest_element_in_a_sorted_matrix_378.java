package priorityqueue;

import java.util.Collections;
import java.util.Comparator;
import java.util.PriorityQueue;

public class kth_smallest_element_in_a_sorted_matrix_378 {
    public static int kthSmallest(int[][] matrix, int k) {
        PriorityQueue<Integer> q = new PriorityQueue<>();

        int counter = 1;
        for (int i = 0; i < matrix.length; i++){
            for (int j = 0; j < matrix[0].length; j++){
                    q.add(matrix[i][j]);
                }
            }
        while (counter < k){
            q.remove();
            counter += 1;
        }
        return q.element();
    }

    public static void main(String[] args){
        //int[][] input = {{1,5,9},{10,11,13},{12,13,15}};
        int[][] input = {{1,2,},{1,2}};
        int result = kthSmallest(input, 2);
        System.out.println(result);
    }
}
