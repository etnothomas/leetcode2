package binarysearch;

public class h_index_II_275 {

    public static int search(int[] citations, int total, int current, int low, int high){
        int middle = low + (high - low) / 2;
        if (low > high) return current;
        else if (citations[middle] <= total - middle) return search(citations, total, Math.max(current, citations[middle]), middle + 1, high);
        else return search(citations, total, Math.max(current, total - middle), low, middle - 1);
    }
    public static int hIndex(int[] citations) {
        if (citations.length == 1) return Math.min(1, Math.max(0, citations[0]));
        else return search(citations, citations.length, 0, 0, citations.length - 1);
    }

    public static void main(String[] args){
        int[] input = {0, 0, 1};
        int result = hIndex(input);
        System.out.println(result);
    }
}
