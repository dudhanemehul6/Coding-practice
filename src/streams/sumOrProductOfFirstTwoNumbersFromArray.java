package streams;

import java.util.Arrays;

public class sumOrProductOfFirstTwoNumbersFromArray {

    public static void main(String[] args) {
        Integer[] array = {2, 19,3,4,5,6};

        Integer reduce = Arrays.stream(array)
                .limit(2)
                .reduce(1, (a, b) -> a * b);

        System.out.println(reduce);
    }
}
