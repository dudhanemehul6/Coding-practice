package streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.OptionalInt;
import java.util.stream.Collectors;

public class sortElementsBasedOnLongestLengthWord {

    public static void main(String[] args) {
        List<String> list = Arrays.asList("mehul", "akash", "anjali", "dhaneshwar");

        List<String> collect = list.stream()
                .sorted(Comparator.comparing(String::length).reversed())
                .collect(Collectors.toList());

        System.out.println(collect);

        // Max length string
        String string = list.stream()
                .max(Comparator.comparing(String::length)).get();

        System.out.println(string);

        //min length string
        String string1 = list.stream()
                .min(Comparator.comparing(String::length)).get();

        System.out.println(string1);


        int minLength = list.stream()
                .map(String::length)
                .mapToInt(value -> value)
                .min().getAsInt();

        List<String> collect1 = list.stream()
                .filter(word -> word.length() == minLength)
                .collect(Collectors.toList());

        System.out.println(collect1);
    }
}
