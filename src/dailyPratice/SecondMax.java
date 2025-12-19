package dailyPratice;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

public class SecondMax {

    public static void main(String[] args) {
        Integer[] integers = {2,4,6,18,19,38, 38, 25, 10};
        Integer max = Integer.MIN_VALUE;
        Integer secondMax = Integer.MIN_VALUE;
        for(int i=0; i<=integers.length-1; i++) {
            if(integers[i]>max) {
                secondMax = max;
                max = integers[i];
            } else if (integers[i]>secondMax && integers[i]!=max) {
                secondMax = integers[i];
            }
        }

        System.out.println(secondMax);

        Integer secMax = Arrays.stream(integers)
                .sorted(Comparator.reverseOrder())
                .skip(1).findFirst().get();

        System.out.println(secMax);

        Integer firstMax = Arrays.stream(integers)
                .distinct()
                .sorted(Collections.reverseOrder())
                .findFirst().get();

        System.out.println(firstMax);
    }
}
