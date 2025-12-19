package mcardInterviewPractice;

public class LongestCommonPrefixInArray {

    public static void main(String[] args) {
        String[] array = {"flower", "flo", "flight", "fly"};

        System.out.println(longestPrefix(array) );


    }

    public static String longestPrefix(String[] array) {
        if(array == null || array.length == 0) {
            return "";
        }

        String prefix = array[0];
        for (int i=1; i<=array.length-1; i++) {

            while (array[i].indexOf(prefix)!=0) {
                prefix = prefix.substring(0, prefix.length()-1);
                if(prefix.isEmpty()) {
                    return "";
                }
            }
        }
     return  prefix;
    }
}
