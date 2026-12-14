package com.rv.bytebytego.stacks;

import com.sun.jdi.IntegerValue;

import java.util.ArrayList;
import java.util.List;

public class EvaluateExpression {

    public double solve(String str) {
        List<Double> operand = new ArrayList<>();
        char[] input = str.toCharArray();
        int multiplier = 1;
        for (int index = 0; index < input.length; index++) {
            if ("0123456789".contains(""+input[index])) {
                int no = 0;
                while(index < input.length && "0123456789".contains(""+input[index])) {
                    no= no*10 + (input[index] - '0');
                    index++;
                }
                operand.add((double) no*multiplier);
                multiplier = 1;
                index--;
            } else if (input[index] == '-') {
                multiplier = -1;
            } else if (input[index] == '(') {
                int count = 1;
                index++;
                int rem  = index;
                while(count != 0) {
                    if (input[index] == '(')
                        count++;
                    else if (input[index] == ')') count--;
                    index++;
                }
                index--;
                operand.add(multiplier*solve(str.substring(rem, index)));
                multiplier = 1;
            }
        }
        double ans = 0;
        for (double no : operand) {
            ans += no;
        }
        return ans;
    }
}
