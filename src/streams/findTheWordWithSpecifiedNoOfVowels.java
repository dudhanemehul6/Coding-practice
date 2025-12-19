package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class findTheWordWithSpecifiedNoOfVowels {

    public static void main(String[] args) {
        String input = "I am learning streams api in java";

        List<String> collect = Arrays.stream(input.split(" "))
                .filter(word -> word.replaceAll("[^aeiouAEIOU]", "").length() == 2)
                .collect(Collectors.toList());

        System.out.println(collect);
    }
}
