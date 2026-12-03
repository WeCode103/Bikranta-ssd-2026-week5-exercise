package testing;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Starter test suite for Step 1.
 * 
 * In Step 1, students will complete these tests to verify:
 * - Default, 1-param, and 3-param constructors
 * - isEquilateral(), isIsosceles(), and isScalene() classification
 * - Independent copy() cloning behavior
 * 
 * @author mdixon (adapted by Sudan Pudasaini)
 */
@DisplayName("Step 1: Triangle Classification & Construction Tests")
public class Step1TriangleClassificationTest {

    @Test
    @DisplayName("Default constructor creates an equilateral triangle with sides 1, 1, 1")
    void testDefaultConstructor() {
        Triangle tri = new Triangle();

        assertTrue(tri.isEquilateral(), "Default triangle must be equilateral");
        assertFalse(tri.isScalene(), "Default triangle must not be scalene");
        assertFalse(tri.isIsosceles(), "Default triangle must not be isosceles");
        assertEquals(1, tri.getSideA());
        assertEquals(1, tri.getSideB());
        assertEquals(1, tri.getSideC());
    }

    @Test
    @DisplayName("Single-length constructor creates equilateral triangle with matching sides")
    void testSingleLengthConstructor() {
        Triangle tri = new Triangle(10);

        assertTrue(tri.isEquilateral());
        assertFalse(tri.isScalene());
        assertFalse(tri.isIsosceles());
        assertEquals(10, tri.getSideA());
        assertEquals(10, tri.getSideB());
        assertEquals(10, tri.getSideC());
    }

    @Test
    @DisplayName("Three-argument constructor correctly classifies Equilateral, Isosceles, and Scalene")
    void testThreeArgumentConstructor() {
        Triangle triEqui = new Triangle(10, 10, 10);
        assertTrue(triEqui.isEquilateral());
        assertFalse(triEqui.isScalene());
        assertFalse(triEqui.isIsosceles());

        Triangle triIso = new Triangle(10, 10, 20);
        assertFalse(triIso.isEquilateral());
        assertFalse(triIso.isScalene());
        assertTrue(triIso.isIsosceles());

        Triangle triScalene = new Triangle(10, 20, 30);
        assertFalse(triScalene.isEquilateral());
        assertTrue(triScalene.isScalene());
        assertFalse(triScalene.isIsosceles());
    }

    @Test
    @DisplayName("isScalene correctly handles side order variations (permutation path testing)")
    void testIsScalenePermutations() {
        Triangle tri1 = new Triangle(1, 2, 3);
        assertTrue(tri1.isScalene());

        Triangle tri2 = new Triangle(3, 2, 1);
        assertTrue(tri2.isScalene());

        Triangle tri3 = new Triangle(2, 3, 1);
        assertTrue(tri3.isScalene());
    }

    @Test
    @DisplayName("isIsosceles correctly handles different pairs of equal sides")
    void testIsIsoscelesPermutations() {
        Triangle triAB = new Triangle(10, 10, 20); // A == B != C
        assertTrue(triAB.isIsosceles());

        Triangle triBC = new Triangle(20, 10, 10); // B == C != A
        assertTrue(triBC.isIsosceles());

        Triangle triAC = new Triangle(10, 20, 10); // A == C != B
        assertTrue(triAC.isIsosceles());
    }

    @Test
    @DisplayName("copy() creates an independent deep clone without affecting the original")
    void testCopyIndependence() {
        Triangle original = new Triangle(5, 5, 5);
        Triangle cloned = original.copy();

        // Mutate clone
        cloned.setSides(10, 20, 30);

        // The original retains its exact side lengths and classification.
        assertEquals(5, original.getSideA());
        assertEquals(5, original.getSideB());
        assertEquals(5, original.getSideC());
        assertTrue(original.isEquilateral());
        assertFalse(original.isScalene());

        // The clone owns its independent state after mutation.
        assertEquals(10, cloned.getSideA());
        assertEquals(20, cloned.getSideB());
        assertEquals(30, cloned.getSideC());
        assertTrue(cloned.isScalene());
        assertFalse(cloned.isEquilateral());
    }
}
