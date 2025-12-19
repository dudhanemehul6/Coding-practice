package streams;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class printStringInIncrementOrder {

    public static void main(String[] args) {
       String input ="abcd";

        String collect = input.chars()
                .mapToObj(ch -> String.valueOf((char) (ch + 1)))
                .collect(Collectors.joining());

        System.out.println(collect);


        String[] inputs = {"abcd", "jklm", "pqrs"};

        String collect1 = Arrays.stream(inputs)
                .map(word -> word.chars().mapToObj(ch -> String.valueOf((char) (ch + 1))).collect(Collectors.joining()))
                .collect(Collectors.joining( " "));

        System.out.println(collect1);
    }
}
