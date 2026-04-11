package twopointers;

public class compare_version_numbers_165 {

    public static int stringToInt(String s){
        try{
            return Integer.parseInt(s);
        } catch (Exception e) {
            return 0;
        }
    }

    public static int compareVersion(String version1, String version2) {
        int pointer1 = 0;
        int pointer2 = 0;
        while (pointer1 < version1.length() || pointer2 < version2.length()){
            StringBuilder v1 = new StringBuilder();
            StringBuilder v2 = new StringBuilder();
            while (pointer1 < version1.length() && version1.charAt(pointer1) != '.'){
                v1.append(version1.charAt(pointer1));
                pointer1++;
            }
            while (pointer2 < version2.length() && version2.charAt(pointer2) != '.'){
                v2.append(version2.charAt(pointer2));
                pointer2++;
            }
            int v1I = stringToInt(v1.toString());
            int v2I = stringToInt(v2.toString());
            if (v1I > v2I) return 1;
            if (v2I > v1I) return -1;
            pointer1++;
            pointer2++;
        }
        return 0;
    }

    public static void main(String[] args){
        String input1 = "1.2";
        String input2 = "1.2.005";
        int result = compareVersion(input1, input2);
        System.out.println(result);
    }
}
