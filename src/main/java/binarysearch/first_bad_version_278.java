package binarysearch;

public class first_bad_version_278 {

    public static boolean isBadVersion(int n){
        return true;
    }

    public static int search(int start, int end){
        int middle = start + (end - start) / 2;
        if (start >= end) return start;
        else if (isBadVersion(middle)) return search(start, middle);
        else return search(middle + 1, end);
    }

    public int firstBadVersion(int n) {
        return search(1, n);
    }

    public static void main(String[] args){

    }
}
