package mcardInterviewPractice;

import java.util.HashMap;
import java.util.Map;

public class TwoSumProblem {

    public static void main(String[] args) {
        Integer[] array = {2,4,1,7,6,1,3, 5};
        Integer target = 13;

        for(int i=0; i<=array.length-1; i++) {
            for (int j = i+1; j<=array.length-1; j++) {
                if (array[i] + array[j]  == target) {
                    System.out.println("firstIndex = "+i + "-secondIndex = "+j);
                }
            }
        }

        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i<=array.length-1; i++) {
            Integer num = target - array[i];
            if(map.containsKey(num)) {
                System.out.println("firstIndex="+map.get(num) + "secondMax="+i);
            } else {
                map.put(array[i], i);
            }
        }
    }
}
