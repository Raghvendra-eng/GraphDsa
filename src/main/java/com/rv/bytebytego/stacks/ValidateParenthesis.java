package com.rv.bytebytego.stacks;

import java.util.Stack;

public class ValidateParenthesis {

    public boolean solve(String str) {
        Stack<Character> stack = new Stack<>();
        String openingBraces = "({[";
        for (int i = 0; i < str.length(); i++) {
            if (openingBraces.contains(""+str.charAt(i))) {
                stack.push(str.charAt(i));
            } else {
                if (stack.isEmpty()) return false;
                if(isMatching(str.charAt(i), stack.peek())) {
                    stack.pop();
                } else return false;
            }
        }
        return stack.size() == 0;
    }

    private boolean isMatching(char closing, Character opening) {
        if ((closing == ')' && opening == '(') || (closing == '}' && opening == '{') || (closing == ']' && opening == '['))
            return true;
        return false;
    }
}
