package practice;

import java.util.concurrent.*;

public class Palindrome extends  Thread{

    public static void main(String[] args) {
        String s1 = "madam";

        if(isPalindrome(s1)) {
            System.out.println("palindrome");
        } else {
            System.out.println("not palindrom");
        }

    }

    public static boolean isPalindrome(String s1) {

        String[] split = s1.split("");
        String reverse = "";
        for(int i=split.length-1; i>=0; i--) {
            reverse = reverse + split[i];
        }

        if(reverse.equals(s1)) {
            return true;
        }
        return false;
    }
}
