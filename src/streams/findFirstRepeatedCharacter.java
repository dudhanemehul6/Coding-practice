package streams;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class findFirstRepeatedCharacter {

    public static void main(String[] args) {
        String input = "agdhahajaj";

        String string = Arrays.stream(input.split(""))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() > 1)
                .map(entry -> entry.getKey()).findFirst().get();

        System.out.println(string);
    }
}
