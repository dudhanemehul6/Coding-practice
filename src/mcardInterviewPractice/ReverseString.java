package mcardInterviewPractice;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class ReverseString {

    public static void main(String[] args) {
        String s1  = "mehul";

        String[] split = s1.split("");
        String  reverse = "";
        for(int i=split.length-1; i>=0; i--) {
            reverse = reverse + split[i];
        }
        System.out.println(reverse);


        int left = 0;
        int right = split.length - 1;

        while(left<right) {
            String temp = split[left];
            split[left] = split[right];
            split[right] = temp;
            left++;
            right--;
        }

        System.out.println(String.join("", split));

        StringBuilder stringBuilder = new StringBuilder(s1);
        System.out.println(stringBuilder.reverse().toString());

        List<String> collect = Arrays.stream(s1.split(""))
                .collect(Collectors.toList());
        Collections.reverse(collect);
        System.out.println(String.join("", collect));


    }
}
