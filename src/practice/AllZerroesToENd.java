package practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class AllZerroesToENd {

    public static void main(String[] args) {
        Integer[] array = {1,2,0,3,0,5,0,8,0};

        List<Integer> nonZeroElement = new ArrayList<>();
        List<Integer> zeroElement = new ArrayList<>();
        for(int i=0; i<=array.length-1; i++) {
            if(array[i] == 0) {
                zeroElement.add(array[i]);
            } else {
                nonZeroElement.add(array[i]);
            }
        }

        for(int i=0; i<=zeroElement.size()-1; i++) {
            nonZeroElement.add(0);
        }

        System.out.println(nonZeroElement);


        List<Integer> collect = Arrays.stream(array)
                .sorted((a, b) -> (a == 0 && b != 0) ? 1 : (a != 0 && b == 0) ? 0 : -1)
                .collect(Collectors.toList());

        List<Integer> collect1 = Arrays.stream(array)
                .sorted(Collections.reverseOrder())
                .collect(Collectors.toList());

        System.out.println(collect1);

        System.out.println(collect);

        for(int i=0; i<=array.length-1; i++) {
            if(array[i] != 0) {
                for(int j=0; j<=array.length-1; j++) {
                   if(array[j]==0) {
                       int temp = array[i];
                       array[i] = array[j];
                       array[j] = temp;
                       break;
                   }
                }
            }
        }

        System.out.println(Arrays.toString(array));

    }
}
