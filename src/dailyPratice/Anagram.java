package dailyPratice;

import java.util.Arrays;
import java.util.stream.Collectors;

public class Anagram {

    public static void main(String[] args) {
        String s1 = "silent";
        String s2 = "listen";

        if(isAnagram(s1, s2)) {
            System.out.println("both string are anagrams");
        } else {
            System.out.println("not anagrams");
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

    public static boolean isAnagram1(String s1, String s2) {
        if(s1.length() != s2.length()) {
            return false;
        }

        String collect1 = s1.toLowerCase().chars().mapToObj(String::valueOf).sorted().collect(Collectors.joining());
        String collect2 = s1.toLowerCase().chars().mapToObj(String::valueOf).sorted().collect(Collectors.joining());
        return collect1.equals(collect2);
    }
}
