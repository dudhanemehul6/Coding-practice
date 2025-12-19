package mcardInterviewPractice;

public class palindromSTring {

    public static void main(String[] args) {
        String input = "akash";

        if(isPalindrome(input)) {
            System.out.println("plaindrom");
        } else {
            System.out.println(" not plaindrom");
        }
    }

    public static boolean isPalindrome(String input) {

        int left =0;
        int right = input.length()-1;

        String[] split = input.split("");

        while (left<right) {
            if(!split[left].equals(split[right])) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
