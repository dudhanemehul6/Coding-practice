package mcardInterviewPractice;

import java.util.Stack;

public class paranthesisBalancing {

    public static void main(String[] args) {

        String input  = "{}[]()";
        if(isParanthesisBalanced(input)) {
            System.out.println("balanced");
        } else {
            System.out.println("not bqalanced");
        }


    }

    public static boolean isParanthesisBalanced(String input) {
        Stack<Character> stack = new Stack<>();
        for(int i=0; i<=input.length()-1; i++) {
            char ch = input.charAt(i);
            if(ch == '{' || ch == '(' || ch == '[') {
                stack.push(ch);
            } else {
                if(stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if((ch == '}' && top!='{') || (ch == ')' && top!='(') || (ch == ']' && top!='[')) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
