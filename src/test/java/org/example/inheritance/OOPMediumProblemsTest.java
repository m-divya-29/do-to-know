package org.example.inheritance;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for OOPMediumProblems
 * Contains test cases including edge cases for all problems
 */
class OOPMediumProblemsTest {
    private OOPMediumProblems problems = new OOPMediumProblems();

    @Test
    void testCalculateShapeAreas_NormalCase() {
        double[] result = problems.calculateShapeAreas(2.0, 3.0, 4.0);
        assertNotNull(result, "Result should not be null");
        assertEquals(2, result.length, "Should return array with 2 elements");
        assertEquals(Math.PI * 4, result[0], 0.001, "Circle area should be correct");
        assertEquals(12.0, result[1], 0.001, "Rectangle area should be correct");
    }

    @Test
    void testCalculateShapeAreas_ZeroValues() {
        double[] result = problems.calculateShapeAreas(0.0, 0.0, 0.0);
        assertEquals(0.0, result[0], 0.001, "Circle area with zero radius should be 0");
        assertEquals(0.0, result[1], 0.001, "Rectangle area with zero dimensions should be 0");
    }

    @Test
    void testOverloading_NormalCase() {
        double[] result = problems.demonstrateOverloading();
        assertNotNull(result, "Result should not be null");
        assertEquals(3, result.length, "Should return array with 3 elements");
        assertEquals(5.0, result[0], 0.001, "Two parameter add should work");
        assertEquals(9.0, result[1], 0.001, "Three parameter add should work");
        assertEquals(14.0, result[2], 0.001, "Array parameter add should work");
    }

    @Test
    void testMultipleInterfaces() {
        String[] result = problems.demonstrateMultipleInterfaces();
        assertNotNull(result, "Result should not be null");
        assertEquals(3, result.length, "Should return array with 3 elements");
        assertEquals("Making a call", result[0], "Phone interface method should work");
        assertEquals("Taking a photo", result[1], "Camera interface method should work");
        assertEquals("Playing music", result[2], "MusicPlayer interface method should work");
    }

    @Test
    void testComposition_NormalCase() {
        String result = problems.demonstrateComposition("Intel i7", 16);
        assertEquals("Computer with Intel i7 CPU and 16GB RAM", result,
            "Should correctly compose computer specification");
    }

    @Test
    void testComposition_EmptyCPU() {
        String result = problems.demonstrateComposition("", 16);
        assertEquals("Computer with  CPU and 16GB RAM", result,
            "Should handle empty CPU model");
    }

    @Test
    void testComposition_ZeroRAM() {
        String result = problems.demonstrateComposition("Intel i7", 0);
        assertEquals("Computer with Intel i7 CPU and 0GB RAM", result,
            "Should handle zero RAM size");
    }

    @Test
    void testProtectedAccess_NormalCase() {
        String result = problems.demonstrateProtectedAccess("test data");
        assertEquals("Processing: test data with enhancement", result,
            "Should correctly process data");
    }

    @Test
    void testProtectedAccess_EmptyString() {
        String result = problems.demonstrateProtectedAccess("");
        assertEquals("Processing:  with enhancement", result,
            "Should handle empty string");
    }
}
