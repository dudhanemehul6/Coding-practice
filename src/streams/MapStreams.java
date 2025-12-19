package streams;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MapStreams {

    public static void main(String[] args) {
        Map<Integer, String> map = new HashMap<>();
        map.put(1, "mehul");
        map.put(3, "akash");
        map.put(4, "akshay");
        map.put(5, "mahesh");
        map.put(6, "minal");

        List<Map.Entry<Integer, String>> collect = map.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue())
                .collect(Collectors.toList());

        System.out.println(collect);
    }
}
