package mcardInterviewPractice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.OptionalInt;

public class findMaxLenthWordFromArray {

    public static void main(String[] args) {

        String[] array = {"akshay", "Akash", "mehul", "minal", "dhaneshwar"};

        String string = Arrays.stream(array)
                .max(Comparator.comparingInt(String::length))
                .get();

        OptionalInt max = Arrays.stream(array)
                .map(String::length)
                .mapToInt(value -> value)
                .max();
        System.out.println(string);
        System.out.println(max.getAsInt());
    }
}
