package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CreateAListThatContainsOnlyIntegers {

    public static void main(String[] args) {

        String[] array = {"mehul", "123", "453", "hi"};

        List<Integer> collect = Arrays.stream(array)
                .filter(x -> x.matches("[0-9]+"))
                .map(Integer::valueOf)
                .collect(Collectors.toList());

        System.out.println(collect);
    }
}
