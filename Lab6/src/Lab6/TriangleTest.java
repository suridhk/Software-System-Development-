package Lab6;

import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the Triangle class.
 * Covers constructors, setters, type checks (equilateral / isosceles / scalene),
 * perimeter, average length, copy behavior, and edge cases (negatives, large values).
 */
public class TriangleTest {

    // Tests the no-argument constructor (should create an equilateral triangle with side length 1)
    @Test
    public void testDefaultConstructor() {
        Triangle t = new Triangle();

        assertTrue(t.isEquilateral());
        assertEquals(3, t.getPerimeter());
    }

    // Tests the single-parameter constructor (creates an equilateral triangle)
    @Test
    public void testSingleParameterConstructor() {
        Triangle t = new Triangle(5);

        assertTrue(t.isEquilateral());
        assertEquals(15, t.getPerimeter());
    }

    // Tests the three-parameter constructor with a scalene (3-4-5) triangle
    @Test
    public void testThreeParameterConstructor() {
        Triangle t = new Triangle(3, 4, 5);

        assertTrue(t.isScalene());
        assertEquals(12, t.getPerimeter());
    }

    // Tests calculation of the average side length
    @Test
    public void testAverageLength() {
        Triangle t = new Triangle(3, 6, 9);

        assertEquals(6, t.getAverageLength());
    }

    // Tests isosceles detection (two equal sides) and confirms it is not equilateral
    @Test
    public void testIsIsosceles() {
        Triangle t = new Triangle(5, 5, 3);

        assertTrue(t.isIsosceles());
        assertFalse(t.isEquilateral());
    }

    // Tests equilateral detection and confirms it is not scalene
    @Test
    public void testIsEquilateral() {
        Triangle t = new Triangle(5, 5, 5);

        assertTrue(t.isEquilateral());
        assertFalse(t.isScalene());
    }

    // Tests scalene detection and confirms it is not isosceles
    @Test
    public void testIsScalene() {
        Triangle t = new Triangle(3, 4, 5);

        assertTrue(t.isScalene());
        assertFalse(t.isIsosceles());
    }

    // Tests setSides with three parameters (scalene)
    @Test
    public void testSetSidesThreeParameters() {
        Triangle t = new Triangle();

        t.setSides(3, 4, 5);

        assertTrue(t.isScalene());
        assertEquals(12, t.getPerimeter());
    }

    // Tests setSides with one parameter (equilateral)
    @Test
    public void testSetSidesOneParameter() {
        Triangle t = new Triangle();

        t.setSides(5);

        assertTrue(t.isEquilateral());
        assertEquals(15, t.getPerimeter());
    }

    // Tests setSides with two parameters (isosceles: a, b, a)
    @Test
    public void testSetSidesTwoParameters() {
        Triangle t = new Triangle();

        t.setSides(5, 3);

        assertTrue(t.isIsosceles());
        assertFalse(t.isScalene());
        assertEquals(13, t.getPerimeter());
    }

    // Tests the copy() method: verifies deep copy behavior (original remains unchanged)
    @Test
    public void testCopy() {

        Triangle original = new Triangle(3, 4, 5);

        Triangle copied = original.copy();

        // Check that the copied triangle has the same values
        assertTrue(copied.isScalene());
        assertEquals(12, copied.getPerimeter());

        // Change the copied triangle
        copied.setSides(5);

        // Check that the original has not changed
        assertEquals(12, original.getPerimeter());
        assertEquals(15, copied.getPerimeter());
    }

    // Runs the same equilateral test multiple times to check consistency
    @RepeatedTest(3)
    public void testRepeatedEquilateral() {

        Triangle t = new Triangle(5);

        assertTrue(t.isEquilateral());
        assertEquals(15, t.getPerimeter());
    }

    // Parameterized test for isEquilateral using multiple input combinations
    @ParameterizedTest
    @CsvSource({
        "5, 5, 5, true",
        "5, 5, 3, false",
        "3, 4, 5, false",
        "7, 7, 7, true"
    })
    public void testEquilateralParameterized(
            int a, int b, int c, boolean expected) {

        Triangle t = new Triangle(a, b, c);

        assertEquals(expected, t.isEquilateral());
    }

    // Tests that negative side lengths are treated as absolute values (scalene)
    @Test
    public void testNegativeConstructorValues() {

        Triangle t = new Triangle(-3, -4, -5);

        assertTrue(t.isScalene());
        assertEquals(12, t.getPerimeter());
    }

    // Tests single-parameter constructor with a negative value (equilateral)
    @Test
    public void testNegativeSingleConstructor() {

        Triangle t = new Triangle(-5);

        assertTrue(t.isEquilateral());
        assertEquals(15, t.getPerimeter());
    }

    // Tests setSides with negative values (treated as absolute values)
    @Test
    public void testNegativeSetSides() {

        Triangle t = new Triangle();

        t.setSides(-3, -4, -5);

        assertTrue(t.isScalene());
        assertEquals(12, t.getPerimeter());
    }

    // Additional isosceles case: equal second and third sides
    @Test
    public void testIsIsoscelesSecondCombination() {
        Triangle t = new Triangle(3, 5, 5);

        assertTrue(t.isIsosceles());
    }

    // Additional isosceles case: equal first and third sides
    @Test
    public void testIsIsoscelesThirdCombination() {
        Triangle t = new Triangle(5, 3, 5);

        assertTrue(t.isIsosceles());
    }

    // Tests perimeter calculation with large values (uses long to avoid integer overflow)
    @Test
    public void testPerimeterOverflow() {
        Triangle t = new Triangle(1000000000, 1000000000, 1000000000);

        assertEquals(3000000000L, t.getPerimeter());
    }
}