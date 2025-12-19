package streams;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class removeDuplicateFromString {

    public static void main(String[] args) {
        String input = "agdagsaha";

        String[] split = input.split("");
        List<String> list = Arrays.asList(split);
        List<String> collect = list.stream()
                .filter(element -> Collections.frequency(list, element) > 1)
                .collect(Collectors.toList());

        System.out.println(collect);
    }
}
