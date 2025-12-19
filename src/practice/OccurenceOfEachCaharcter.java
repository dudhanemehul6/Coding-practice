package practice;

import java.util.HashMap;
import java.util.Map;

public class OccurenceOfEachCaharcter {

    public static void main(String[] args) {
        String value = "agdhhdfsjadgededjs";

        String[] split = value.split("");
        Map<String, Integer> countMap = new HashMap<>();
        for(int i=0; i<=split.length-1; i++) {
            countMap.put(split[i], countMap.getOrDefault(split[i], 0) + 1);
        }

        System.err.println(countMap);

    }
}
