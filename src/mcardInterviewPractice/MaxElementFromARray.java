package mcardInterviewPractice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.Collectors;

public class MaxElementFromARray {

    public static void main(String[] args) {
        Integer[] array = {42, 12, 23, 27, 48, 19};

        Integer maxEle = array[0];
        for(int i =0; i<=array.length-1; i++) {
            if(array[i]>=maxEle) {
                maxEle = array[i];
            }
        }
        System.out.println(maxEle);

        Integer max = Arrays.stream(array)
                .sorted(Comparator.reverseOrder())
                .findFirst().get();

        int asInt = Arrays.stream(array)
                .mapToInt(x -> x)
                .max().getAsInt();

        System.out.println(asInt);

        System.out.println(max);

    }
}
