package practice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SecondMax {

    public static void main(String[] args) {
        Integer[] integers = {23, 12, 14, 18, 90};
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

        System.out.println("secondMAx----"+secondMax);


        Integer secondmaxElen = Arrays.stream(integers)
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .get();

        System.err.println("second max----"+secondmaxElen);

    }
}
