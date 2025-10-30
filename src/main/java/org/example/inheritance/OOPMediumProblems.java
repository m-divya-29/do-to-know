package org.example.inheritance;

import java.util.*;

/**
 * Medium-level Java OOP problems focusing on advanced inheritance concepts.
 */
public class OOPMediumProblems {

    /**
     * Problem 1: Abstract Classes vs Concrete Classes
     *
     * Learning objectives:
     * 1. Why we need abstract classes (incomplete/template classes)
     * 2. Difference between abstract and concrete methods
     * 3. Why can't we instantiate abstract classes
     * 4. When to use abstract class vs interface
     *
     * Create hierarchy:
     * - Abstract Shape class with abstract calculateArea()
     * - Concrete Circle and Rectangle classes
     * Shape shape = new Shape(); // This should not be allowed!
     * Shape circle = new Circle(2.0); // This is allowed
     *
     * Key concepts:
     * 1. Abstract class can have both abstract and concrete methods
     * 2. Child MUST implement all abstract methods
     * 3. Abstract class can have constructor even though it can't be instantiated
     *
     * @param radius Circle radius
     * @param width Rectangle width
     * @param height Rectangle height
     * @return Array containing [circle area, rectangle area]
     */
    public double[] calculateShapeAreas(double radius, double width, double height) {
        // TODO: Implement this method
        return null;
    }

    /**
     * Problem 2: Method Overloading vs Overriding
     *
     * Learning objectives:
     * 1. Difference between overloading (same name, different parameters) and
     *    overriding (same name, same parameters)
     * 2. How Java selects which overloaded method to call
     * 3. Method overloading with inheritance
     *
     * Create:
     * Calculator with:
     * - add(a,b)
     * - add(a,b,c)         // Overloaded in same class
     * ScientificCalculator with:
     * - add(double[] nums) // Overloaded in child class
     * - add(a,b)          // Overridden from parent
     *
     * Key concept: Method selection depends on:
     * 1. Number of parameters
     * 2. Type of parameters
     * 3. Order of parameters
     *
     * @return Array containing results of all three add operations
     */
    public double[] demonstrateOverloading() {
        // TODO: Implement this method
        return null;
    }

    /**
     * Problem 3: Multiple Interface Implementation
     *
     * Learning objectives:
     * 1. How Java achieves "multiple inheritance" through interfaces
     * 2. How to resolve conflicts between interface methods
     * 3. Default methods in interfaces
     *
     * Create:
     * interface Phone { makeCall(); }
     * interface Camera { takePhoto(); }
     * interface MusicPlayer { playMusic(); default void stop() { } }
     * class SmartPhone implements Phone, Camera, MusicPlayer
     *
     * Key concepts:
     * 1. Class can implement multiple interfaces
     * 2. Interface can have default methods (Java 8+)
     * 3. Diamond problem solution in Java
     *
     * @return Array containing results of all three actions
     */
    public String[] demonstrateMultipleInterfaces() {
        // TODO: Implement this method
        return null;
    }

    /**
     * Problem 4: Composition vs Inheritance
     *
     * Learning objectives:
     * 1. When to use composition over inheritance
     * 2. HAS-A relationship vs IS-A relationship
     * 3. Loose coupling through composition
     *
     * Instead of:
     * class Computer extends CPU // WRONG! Computer is not a CPU
     *
     * Do:
     * class Computer {
     *     private CPU cpu;    // Computer HAS-A CPU
     *     private RAM ram;    // Computer HAS-A RAM
     * }
     *
     * Key concept: Prefer composition over inheritance when there's no true IS-A relationship
     *
     * @param cpuModel CPU model string
     * @param ramSize RAM size in GB
     * @return Computer specification string
     */
    public String demonstrateComposition(String cpuModel, int ramSize) {
        // TODO: Implement this method
        return null;
    }

    /**
     * Problem 5: Access Modifiers and Inheritance
     *
     * Learning objectives:
     * 1. How protected differs from private and public
     * 2. Package-private access (default)
     * 3. Access modifiers with inheritance
     *
     * Create:
     * class DataProcessor {
     *     private String privateMethod()   // Not inherited
     *     protected String protectedMethod() // Inherited by subclass
     *     String packageMethod()          // Accessible in same package
     *     public String publicMethod()    // Accessible everywhere
     * }
     *
     * Key concepts:
     * 1. protected members are inherited but have restricted access
     * 2. private members are not inherited
     * 3. package-private allows access within the same package
     *
     * @param data Input string to process
     * @return Processed string showing access levels
     */
    public String demonstrateProtectedAccess(String data) {
        // TODO: Implement this method
        return null;
    }
}
