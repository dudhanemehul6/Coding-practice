package streams;

import java.awt.image.AreaAveragingScaleFilter;
import java.util.Arrays;
import java.util.Comparator;
import java.util.concurrent.ConcurrentMap;

public class findSecondHighestLengthStringInsentence {

    public static void main(String[] args) {
        String input = "i am leaning programming language";

        String string = Arrays.stream(input.split(" "))
                .max(Comparator.comparingInt(String::length))
                .get();

        String string1 = Arrays.stream(input.split(" "))
                .sorted(Comparator.comparingInt(String::length).reversed())
                .skip(1)
                .findFirst().get();

        System.out.println(string1);
    }
}
