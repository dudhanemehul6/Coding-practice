package streams;

import java.util.Arrays;
import java.util.Collections;
import java.util.stream.Collectors;

public class SortELement {

    public static void main(String[] args) {
        String input = "mehul";

        char[] charArray = input.toCharArray();
        Arrays.sort(charArray);

        System.out.println(String.valueOf(charArray));

        String collect = Arrays.stream(input.split(""))
                .sorted(Collections.reverseOrder()).collect(Collectors.joining(""));

        System.out.println(collect);
    }
}
