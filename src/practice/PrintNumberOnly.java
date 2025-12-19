package practice;

import java.util.Arrays;
import java.util.stream.Collectors;

public class PrintNumberOnly {

    public static void main(String[] args) {
        String s = "ahdh3537282syhsgda";
        char[] charArray = s.toCharArray();

        for(int i =0; i<=charArray.length-1; i++) {
            if(Character.isDigit(charArray[i])) {
                System.out.println(charArray[i]);
            }
        }

        String[] split = s.split("");

        String collect = s.chars().filter(value -> !Character.isDigit(value))
                .mapToObj(ch -> String.valueOf((char) ch))
                .collect(Collectors.joining());

        System.out.println(collect);

    }
}
