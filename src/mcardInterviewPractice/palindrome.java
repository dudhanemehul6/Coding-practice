package mcardInterviewPractice;

public class palindrome {

    public static void main(String[] args) {
        Integer num = 123;

        if(isPalindrome(num)) {
            System.out.println("palindrome");
        } else {
            System.out.println("no palindrome");
        }
    }

    public static boolean isPalindrome(Integer num) {
        Integer originalNum = num;
        Integer reverse = 0;
        while (num!=0) {
            int digit = num % 10;
            reverse = reverse * 10 + digit;
            num = num / 10;
        }

        System.out.println(originalNum);
        if(reverse.equals(originalNum)) {
            return true;
        } else {
            return false;
        }
    }
}
