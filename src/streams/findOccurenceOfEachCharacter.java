package streams;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class findOccurenceOfEachCharacter {

    public static void main(String[] args) {
        String input = "ahdhajdgaj";

        String[] split = input.split("");

        Map<String, Long> collect = Arrays.stream(split)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        System.out.println(collect);
    }
}
