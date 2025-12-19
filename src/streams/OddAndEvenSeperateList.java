package streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class OddAndEvenSeperateList {

    public static void main(String[] args) {
        Integer[] array = {1,2,1,3,4,51,27,18,20};

        Map<Boolean, List<Integer>> collect = Arrays.stream(array)
                .collect(Collectors.partitioningBy(input -> input % 2 == 0));

        System.out.println(collect.get(true));
        System.out.println(collect.get(false));


        Map<String, List<Integer>> collect1 = Arrays.stream(array)
                .collect(Collectors.groupingBy(value -> value % 2 == 0 ? "even" : "odd"));

        System.out.println(collect1.get("even"));
        System.out.println(collect1.get("odd"));
    }
}
