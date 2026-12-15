package com.rv.bytebytego.stacks;

import java.util.Stack;

public class QueueUsingStack {
    private Stack<Integer> stack;

    public QueueUsingStack() {
        this.stack = new Stack<>();
    }

    public void enqueue(int value) {
        this.stack.push(value);
    }

    public int dequeue() {
        if (stack.isEmpty()) return -1;
        Stack<Integer> temp = new Stack<>();
        while(!stack.isEmpty()) {
            temp.push(stack.peek());
            stack.pop();
        }
        int ans = temp.pop();
        while(!temp.isEmpty()) {
            stack.push(temp.peek());
            temp.pop();
        }
        return ans;
    }

    public int peek() {
        if (stack.isEmpty()) return -1;
        Stack<Integer> temp = new Stack<>();
        while(!stack.isEmpty()) {
            temp.push(stack.peek());
            stack.pop();
        }
        int ans = temp.peek();
        while(!temp.isEmpty()) {
            stack.push(temp.peek());
            temp.pop();
        }
        return ans;
    }
}
