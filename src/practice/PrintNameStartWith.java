package practice;

import com.sun.jdi.Value;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class PrintNameStartWith {

    public static void main(String[] args) {
        String[] input = {"Mehul", "AKash", "Akshay", "Dhaneshwar"};

        List<String> a = Arrays.stream(input)
                .filter(value -> value.startsWith("a"))
                .collect(Collectors.toList());
        System.out.println(a);

        String s = Arrays.stream(input)
                .max(Comparator.comparingInt(value -> value.length()))
                .get();
        System.out.println(s);

        int asInt = Arrays.stream(input)
                .mapToInt(String::length)
                .max().getAsInt();
        System.out.println(asInt);
    }
}
