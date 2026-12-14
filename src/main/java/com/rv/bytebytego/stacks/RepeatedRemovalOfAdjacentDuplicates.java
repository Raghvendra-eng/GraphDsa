package com.rv.bytebytego.stacks;

import java.util.Stack;

public class RepeatedRemovalOfAdjacentDuplicates {

    public String solve(String str) {
        Stack<Character> stack = new Stack<>();

        for ( int i = 0; i < str.length(); i++) {
            if (!stack.isEmpty() && stack.peek() == str.charAt(i)) {
                stack.pop();
            } else {
                stack.push(str.charAt(i));
            }
        }
        StringBuilder sb = new StringBuilder();
        while (!stack.isEmpty()) {
            sb.append(stack.peek());
            stack.pop();
        }
        sb = sb.reverse();
        return sb.toString();
    }
}
