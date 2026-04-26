package com.practice.maven;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MathUtilsTest {

    @Test
    void testAdd() {
        MathUtils math = new MathUtils();
        assertEquals(5, math.add(2, 3));
    }

    @Test
    void testSubtract() {
        MathUtils math = new MathUtils();
        assertEquals(1, math.subtract(3, 2));
    }
}