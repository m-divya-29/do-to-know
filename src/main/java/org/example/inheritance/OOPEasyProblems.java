package org.example.inheritance;

import java.util.*;

/**
 * Easy-level Java OOP problems focusing on basic inheritance and encapsulation.
 * Implement each method according to the requirements in the problem description.
 */
public class OOPEasyProblems {

    /**
     * Problem 1: Understanding IS-A Relationship and Method Inheritance
     *
     * Learning objectives:
     * 1. How inheritance establishes IS-A relationship (Dog IS-A Animal)
     * 2. Child class inherits parent's methods automatically
     * 3. Child can have its own methods (bark) while using parent's methods (eat)
     *
     * Create a Dog class that inherits from Animal class.
     * Animal class should have an eat() method that returns "Animal eating"
     * Dog class should have a bark() method that returns "Dog barking"
     * Dog should be able to both eat() and bark()
     *
     * Key concept: A Dog object can use both inherited methods (eat) and its own methods (bark)
     *
     * @return Array containing [eat action, bark action]
     */
    public String[] demonstrateBasicInheritance() {
        // TODO: Implement this method
        return null;
    }

    /**
     * Problem 2: Method Overriding and Polymorphism
     *
     * Learning objectives:
     * 1. How method overriding works (@Override)
     * 2. Runtime polymorphism - same method name, different behavior
     * 3. Understanding that parent reference can hold child object
     *
     * Create these classes:
     * Animal with speak() returning "Animal makes sound"
     * Cat extending Animal, overriding speak() to return "Cat meows"
     *
     * Then demonstrate:
     * Animal animal = new Animal();  // Base class reference, base class object
     * Animal cat = new Cat();        // Base class reference, derived class object
     *
     * Key concept: Animal cat = new Cat() is valid, but the method called depends
     * on the actual object type (Cat), not the reference type (Animal)
     *
     * @return Array containing [animal speak output, cat speak output]
     */
    public String[] demonstrateMethodOverriding() {
        // TODO: Implement this method
        return null;
    }

    /**
     * Problem 3: Encapsulation and Data Hiding
     *
     * Learning objectives:
     * 1. Why private fields are important (data hiding)
     * 2. How to implement getters/setters properly
     * 3. Why direct field access is discouraged
     *
     * Create a BankAccount that properly encapsulates its balance:
     * - Private balance field (data hiding)
     * - Public constructor to initialize
     * - Public deposit method (data validation)
     * - Public getBalance method (controlled access)
     *
     * Key concept: Private fields can only be accessed through public methods,
     * allowing for validation and controlled access
     *
     * @param initialAmount Initial balance
     * @param depositAmount Amount to deposit
     * @return Final balance after deposit
     */
    public double demonstrateEncapsulation(double initialAmount, double depositAmount) {
        // TODO: Implement this method
        return 0.0;
    }

    /**
     * Problem 4: Constructor Chaining and Super
     *
     * Learning objectives:
     * 1. How constructors work in inheritance
     * 2. Why and how to use super()
     * 3. Order of constructor execution (parent first, then child)
     *
     * Create:
     * Person class with name field and constructor
     * Student extending Person with additional grade field
     *
     * Demonstrate:
     * - Proper constructor chaining using super
     * - Why super() must be first statement in constructor
     * - How parent fields are initialized through super
     *
     * Key concept: Child constructor must initialize parent's fields through super(),
     * and this must be the first statement in the constructor
     *
     * @param name Student's name
     * @param grade Student's grade
     * @return Description combining name and grade
     */
    public String demonstrateConstructorInheritance(String name, int grade) {
        // TODO: Implement this method
        return null;
    }

    /**
     * Problem 5: Interface Implementation and Polymorphism
     *
     * Learning objectives:
     * 1. Difference between interface and class
     * 2. How one class can implement multiple interfaces
     * 3. Interface as a contract
     *
     * Create:
     * Drawable interface with draw() method
     * Circle class implementing Drawable
     *
     * Then demonstrate:
     * Drawable shape = new Circle();  // Interface reference, implementing class object
     *
     * Key concepts:
     * 1. Interfaces define what a class can do, not how it does it
     * 2. A class must implement ALL methods of an interface
     * 3. Interface reference can hold any implementing class object
     *
     * @return Drawing action description
     */
    public String demonstrateInterface() {
        // TODO: Implement this method
        return null;
    }
}
