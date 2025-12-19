package mcardInterviewPractice;

import java.util.Arrays;
import java.util.Collection;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class RevreseEachWordInSetence {

    public static void main(String[] args) {
        String input = "this is mehul";
        String[] split = input.split(" ");
        String reverse = "";
        for(int i = 0; i<=split.length-1; i++) {
            String word = split[i];
            for(int j =word.length()-1; j>=0; j--) {
                reverse = reverse + word.charAt(j);
            }
            reverse = reverse + " ";
        }
        System.out.println(reverse);

        String collect = Arrays.stream(input.split(" "))
                .map(word -> new StringBuilder(word).reverse().toString())
                .collect(Collectors.joining(" "));

        System.out.println(collect);
    }
}
