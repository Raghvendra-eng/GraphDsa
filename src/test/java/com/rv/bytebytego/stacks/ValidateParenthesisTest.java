package com.rv.bytebytego.stacks;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ValidateParenthesisTest {
    ValidateParenthesis obj = new ValidateParenthesis();
    @Test
    public void test(){
        assertTrue(obj.solve("([]{})"));
        assertFalse(obj.solve("([]{)}"));
    }

}