package streams;

import java.util.*;
import java.util.stream.Collectors;

public class sortElementBasedOnFirstCharacter {

    public static void main(String[] args) {
        List<String> list = Arrays.asList("mehul", "akash", "anjali", "minal");

        List<String> collect = list.stream()
                .sorted().collect(Collectors.toList());

        System.out.println(collect);


        List<String> sorted = list.stream()
                .sorted(Comparator.comparing(s -> s.charAt(0)))
                .collect(Collectors.toList());

        System.out.println(sorted);


        List<String> list1 = Arrays.asList("mehul", "dhaneshwar", "akash", "anjali", "sita");

        List<String> sorted1 = list1.stream()
                .sorted(Comparator.comparingInt(s -> s.charAt(s.length() - 1)))
                .collect(Collectors.toList());

        System.out.println("original: " + list1);
        System.out.println("sorted  : " + sorted1);
    }
}
