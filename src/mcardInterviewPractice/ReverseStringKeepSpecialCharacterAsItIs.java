package mcardInterviewPractice;

public class ReverseStringKeepSpecialCharacterAsItIs {

    public static void main(String[] args) {
        String input = "jagdh@g@^&&hajsd";
        char[] charArray = input.toCharArray();
        int left = 0;
        int right = charArray.length-1;

        while(left<right) {

            if(!Character.isLetterOrDigit(charArray[left])) {
                left++;
                continue;
            }

            if(!Character.isLetterOrDigit(charArray[left])) {
               right--;
               continue;
            }

            char temp = charArray[left];
            charArray[left] = charArray[right];
            charArray[right] = temp;
            left++;
            right--;
        }

        System.out.println(String.valueOf(charArray));
    }
}
