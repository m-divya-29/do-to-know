package org.example.inheritance;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for OOPEasyProblems
 * Contains test cases including edge cases for all problems
 */
class OOPEasyProblemsTest {
    private OOPEasyProblems problems = new OOPEasyProblems();

    @Test
    void testBasicInheritance() {
        String[] result = problems.demonstrateBasicInheritance();
        assertNotNull(result, "Result should not be null");
        assertEquals(2, result.length, "Should return array with 2 elements");
        assertEquals("Animal eating", result[0], "First element should be animal eating action");
        assertEquals("Dog barking", result[1], "Second element should be dog barking action");
    }

    @Test
    void testMethodOverriding() {
        String[] result = problems.demonstrateMethodOverriding();
        assertNotNull(result, "Result should not be null");
        assertEquals(2, result.length, "Should return array with 2 elements");
        assertEquals("Animal makes sound", result[0], "First element should be animal sound");
        assertEquals("Cat meows", result[1], "Second element should be cat sound");
    }

    @Test
    void testEncapsulation_PositiveAmounts() {
        double result = problems.demonstrateEncapsulation(100.0, 50.0);
        assertEquals(150.0, result, 0.001, "Balance should be initial + deposit");
    }

    @Test
    void testEncapsulation_ZeroInitial() {
        double result = problems.demonstrateEncapsulation(0.0, 50.0);
        assertEquals(50.0, result, 0.001, "Should handle zero initial balance");
    }

    @Test
    void testEncapsulation_ZeroDeposit() {
        double result = problems.demonstrateEncapsulation(100.0, 0.0);
        assertEquals(100.0, result, 0.001, "Should handle zero deposit");
    }

    @Test
    void testConstructorInheritance_NormalCase() {
        String result = problems.demonstrateConstructorInheritance("John", 10);
        assertEquals("John is in grade 10", result, "Should format name and grade correctly");
    }

    @Test
    void testConstructorInheritance_GradeZero() {
        String result = problems.demonstrateConstructorInheritance("John", 0);
        assertEquals("John is in grade 0", result, "Should handle grade zero");
    }

    @Test
    void testConstructorInheritance_EmptyName() {
        String result = problems.demonstrateConstructorInheritance("", 10);
        assertEquals(" is in grade 10", result, "Should handle empty name");
    }

    @Test
    void testInterface() {
        String result = problems.demonstrateInterface();
        assertNotNull(result, "Result should not be null");
        assertEquals("Drawing a circle", result, "Should return correct drawing description");
    }
}
