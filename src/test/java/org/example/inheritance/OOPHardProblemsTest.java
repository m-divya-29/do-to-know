package org.example.inheritance;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

/**
 * Test class for OOPHardProblems
 * Contains test cases including edge cases and complex scenarios
 */
class OOPHardProblemsTest {
    private OOPHardProblems problems = new OOPHardProblems();

    @Test
    void testTemplateMethod_ValidXML() {
        List<String> result = problems.demonstrateTemplateMethod("<user>John</user>");
        assertNotNull(result, "Result should not be null");
        assertEquals(4, result.size(), "Should have 4 processing steps");
        assertEquals("Validating XML: <user>John</user>", result.get(0));
        assertEquals("Parsing XML structure", result.get(1));
        assertEquals("Transforming XML data", result.get(2));
        assertEquals("Saving processed data", result.get(3));
    }

    @Test
    void testTemplateMethod_EmptyInput() {
        List<String> result = problems.demonstrateTemplateMethod("");
        assertNotNull(result, "Result should not be null");
        assertEquals(4, result.size(), "Should process empty input");
        assertTrue(result.get(0).contains("Validating XML: "));
    }

    @Test
    void testGenericFactory_StringContainer() {
        List<String> result = problems.demonstrateGenericFactory();
        assertNotNull(result, "Result should not be null");
        assertEquals(2, result.size(), "Should create two containers");
        assertEquals("Box containing books", result.get(0));
        assertEquals("Crate containing 42", result.get(1));
    }

    @Test
    void testObserverPattern_MultipleEvents() {
        List<String> result = problems.demonstrateObserverPattern();
        assertNotNull(result, "Result should not be null");
        assertEquals(2, result.size(), "Should have notifications for both events");
        assertTrue(result.get(0).contains("Price changed to: 99.99"));
        assertTrue(result.get(1).contains("Stock changed to: 50"));
    }

    @Test
    void testBuilder_Car() {
        String result = problems.demonstrateBuilder("car");
        assertNotNull(result, "Result should not be null");
        assertTrue(result.contains("Car with V6 engine"));
        assertTrue(result.contains("Sedan body"));
        assertTrue(result.contains("features: GPS"));
    }

    @Test
    void testBuilder_Truck() {
        String result = problems.demonstrateBuilder("truck");
        assertNotNull(result, "Result should not be null");
        assertTrue(result.contains("Truck with V8 engine"));
        assertTrue(result.contains("Extended Cab"));
        assertTrue(result.contains("features: Towing Package"));
    }

    @Test
    void testBuilder_InvalidType() {
        assertThrows(IllegalArgumentException.class, () -> {
            problems.demonstrateBuilder("motorcycle");
        }, "Should throw exception for invalid vehicle type");
    }

    @Test
    void testChainOfResponsibility_ValidRequest() {
        List<String> result = problems.demonstrateChainOfResponsibility("test request");
        assertNotNull(result, "Result should not be null");
        assertEquals(3, result.size(), "Should go through all handlers");
        assertEquals("Authentication check", result.get(0));
        assertEquals("Authorization check", result.get(1));
        assertEquals("Input validation", result.get(2));
    }

    @Test
    void testChainOfResponsibility_EmptyRequest() {
        List<String> result = problems.demonstrateChainOfResponsibility("");
        assertNotNull(result, "Result should not be null");
        assertEquals(3, result.size(), "Should process empty request through chain");
    }
}
