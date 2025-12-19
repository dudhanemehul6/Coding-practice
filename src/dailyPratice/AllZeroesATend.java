package dailyPratice;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class AllZeroesATend {

    public static void main(String[] args) {
        Integer[] integers = {1,2,0,1,0,0,0,1,3,4};

        List<Integer> collect = Arrays.stream(integers)
                .sorted(Collections.reverseOrder())
                .collect(Collectors.toList());

        System.out.println(collect);

        for(int i=0; i<=integers.length-1; i++) {
            if(integers[i]!=0) {
                for(int j=i+1; j<=integers.length-1; j++) {
                    if(integers[j]==0) {
                        int temp = integers[i];
                        integers[i] = integers[j];
                        integers[j] = temp;
                        break;
                    }
                }
            }
        }

        System.out.println(Arrays.toString(integers));
    }
}
