package mcardInterviewPractice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class AllZeroesToStartOrEnd {

    public static void main(String[] args) {

        Integer[] array = {2,0,2,9,0,0,1,4,0};

        List<Integer> nonZeroElemnets = Arrays.stream(array)
                .filter(num -> num != 0)
                .collect(Collectors.toList());

        int sizeOfZeroElement = array.length - nonZeroElemnets.size();

        for(int i=0; i<sizeOfZeroElement; i++)  {
            nonZeroElemnets.add(0);
        }

        System.out.println(nonZeroElemnets);

        for(int i = 0; i<array.length-1; i++) {
            if(array[i]==0) {
                for(int j=i+1; j<array.length-1; j++) {
                   if(array[j]!=0) {
                       Integer temp = array[i];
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
