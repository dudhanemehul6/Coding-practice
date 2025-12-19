package mcardInterviewPractice;

import java.util.Arrays;

public class findLetterWhichSTartsWIthGivenInput {

    public static void main(String[] args) {
        String[] array = {"akshay", "Akash", "mehul", "minal"};

        Arrays.stream(array)
                .filter( word -> word.toLowerCase().startsWith("a"))
                .forEach(System.out::println);
    }
}
