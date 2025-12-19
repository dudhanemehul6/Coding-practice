package streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.OptionalInt;

public class findTheWordThatHasHighestLength {

    public static void main(String[] args) {
        String input = "i am leaning programming language";

        String string = Arrays.stream(input.split(" "))
                .max(Comparator.comparingInt(String::length))
                .get();

        int max = Arrays.stream(input.split(" "))
                .mapToInt(String::length)
                .max().getAsInt();

        System.out.println(max);


        System.out.println(string);
    }
}
