package com.example;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class TestApp {
    @Test
    public void testGradeA() {
        assertEquals("A", App.grade(95));
    }

    @Test
    public void testGradeB() {
        assertEquals("B", App.grade(80));
    }

    @Test
    public void testGradeF() {
        assertEquals("F", App.grade(20));
    }
}