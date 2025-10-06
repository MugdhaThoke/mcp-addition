package com.mcp.addition;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppTest {

    @Test
    void testAddition() {
        int a = 2;
        int b = 3;
        int result = a + b;
        assertEquals(5, result, "Addition should be correct");
    }
}
