package streams;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class findFirstNonRepeatedCharacter {

    public static void main(String[] args) {
        String input = "ahdjkakdajailw";

        String string = Arrays.stream(input.split(""))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() == 1)
                .map(stringLongEntry -> stringLongEntry.getKey())
                .findFirst()
                .get();


        System.out.println(string);

    }
}
