package com.rv.bytebytego.stacks;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EvaluateExpressionTest {
    EvaluateExpression obj = new EvaluateExpression();
    @Test
    void solve() {
        assertEquals(13.0, obj.solve("18-(7+(2-4))"));
    }
}