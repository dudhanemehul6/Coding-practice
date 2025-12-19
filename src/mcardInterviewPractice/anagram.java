package mcardInterviewPractice;

import java.util.Arrays;

public class anagram {

    public static void main(String[] args) {
        String s1 = "silent";
        String s2 = "listen";

        if(isAnagram(s1, s2)) {
            System.out.println("both strings are anagram");
        } else {
            System.out.println("Both strings are not angram");
        }
    }

    public static  boolean isAnagram(String s1, String s2) {
        if(s1.length() != s2.length()) {
            return false;
        }
        char[] charArray = s1.toLowerCase().toCharArray();
        char[] charArray1 = s2.toLowerCase().toCharArray();
        Arrays.sort(charArray);
        Arrays.sort(charArray1);

        return Arrays.equals(charArray, charArray1);
    }
}
