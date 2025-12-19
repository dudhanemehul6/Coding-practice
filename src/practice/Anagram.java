package practice;

import java.util.Arrays;

public class Anagram {
    public static void main(String[] args) {
        String s1 = "silent";
        String s2 = "listen";

        if(isAnagram(s1, s2)) {
            System.out.println("given strings are anagram");
        } else {

            System.out.println("given strings are not anagram");
        }




    }

    public static boolean isAnagram(String s1, String s2) {
        if(s1.length() != s2.length()) {
            return false;
        }

        String[] split1 = s1.split("");
        String[] split2 = s2.split("");

        Arrays.sort(split1);
        Arrays.sort(split2);
        return Arrays.equals(split1, split2);
    }
}
