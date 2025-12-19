package mcardInterviewPractice;

public class LongestCommonPrefixInArray1 {

    public static void main(String[] args) {
        String[] array = {"flower", "fly", "flight", "floor"};

        String longCommonPrefix = longestCommonPrefix(array);
        System.out.println(longCommonPrefix);


    }

    public static String longestCommonPrefix(String[] array) {
        if(array == null || array.length == 0) {
            return "";
        }
        String prefix = array[0];
        for(int i=1; i<=array.length-1; i++) {
            while (array[i].indexOf(prefix) !=0) {
                prefix = prefix.substring(0, prefix.length()-1);
                if(prefix.isEmpty()) {
                    return "";
                }
            }
        }
        return  prefix;
    }
}
