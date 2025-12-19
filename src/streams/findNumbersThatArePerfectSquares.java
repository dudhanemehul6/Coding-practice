package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class findNumbersThatArePerfectSquares {

    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(12,4,16,19,27,36);

        List<Integer> collect = list.stream()
                .filter(num -> {
                    int sqrt = (int) Math.sqrt(num);
                    return sqrt * sqrt == num;
                }).collect(Collectors.toList());

        System.out.println(collect);
    }
}
