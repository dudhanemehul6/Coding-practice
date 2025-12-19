package streams;

import javax.swing.plaf.synth.SynthTreeUI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class UnionOfTwoLists {

    public static void main(String[] args) {
        List<Integer> list1 = new ArrayList<>(Arrays.asList(1, 2, 3, 4));
        List<Integer> list2 = Arrays.asList(1,3,4,6,7);

        list1.retainAll(list2);

        System.out.println(list1);

        List<Integer> collect = Stream.concat(list1.stream(), list2.stream())
                .distinct()
                .collect(Collectors.toList());

        System.out.println(collect);

    }
}
