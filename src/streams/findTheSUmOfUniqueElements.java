package streams;

import java.util.Arrays;

public class findTheSUmOfUniqueElements {

    public static void main(String[] args) {
        Integer[] array = {1,2,1,2,3,4,5,1};

        int sum = Arrays.stream(array)
                .distinct()
                .mapToInt(Integer::intValue)
                .sum();

        System.out.println(sum);
    }
}
