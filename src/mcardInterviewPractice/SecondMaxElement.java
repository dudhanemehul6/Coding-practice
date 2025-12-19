package mcardInterviewPractice;

import java.util.Arrays;
import java.util.Comparator;

public class SecondMaxElement {

    public static void main(String[] args) {
        Integer[] array = {42, 12, 23, 27, 42, 19};
        Integer max = Integer.MIN_VALUE;
        Integer secondMax = Integer.MIN_VALUE;
        for(int i = 0; i<=array.length-1; i++) {
            if(array[i]>max) {
                secondMax = max;
                max= array[i];
            } else if(array[i]>secondMax && array[i]!=max) {
                secondMax = array[i];
            }
        }

        System.out.println(secondMax);


        Integer secMAx = Arrays.stream(array)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst().get();

        System.out.println(secMAx);
    }
}
