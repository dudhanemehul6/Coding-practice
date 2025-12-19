package mcardInterviewPractice;

import java.util.HashSet;
import java.util.Set;

public class LongestSubstringwithoutRepeatingCharacter {

    public static void main(String[] args) {

        String input = "abcdbfaha";
        int left = 0;
        Set<Character> set = new HashSet<>();
        int maxLength = 0;
        for(int right =0; right<=input.length()-1; right++) {
            while (set.contains(input.charAt(right))) {
                set.remove(input.charAt(left));
                left++;
            }
            set.add(input.charAt(right));
            maxLength = Math.max(maxLength, right-left+1);
        }
        System.out.println(maxLength);
    }
}
