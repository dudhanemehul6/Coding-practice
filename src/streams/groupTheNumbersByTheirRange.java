package streams;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class groupTheNumbersByTheirRange {

    public static void main(String[] args) {
        Integer[] array = {1,2,22,45,65,17,89};

        Map<Integer, List<Integer>> collect = Arrays.stream(array)
                .collect(Collectors.groupingBy(x -> x / 10 * 10, LinkedHashMap::new, Collectors.toList()));

        System.out.println(collect);
    }
}
