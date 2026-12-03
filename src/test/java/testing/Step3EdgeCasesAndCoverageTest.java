package testing;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * Step 3: Edge Cases, Negative Bounds & Mutation Verification.
 * 
 * Verifies that:
 * 1. setSides handles negative inputs safely with Math.abs.
 * 2. setSides(int length, int other) correctly updates sides.
 * 3. Triangle calculation bugs have been fully fixed.
 * 
 * @author mdixon (adapted by Sudan Pudasaini)
 */
@DisplayName("Step 3: Edge Cases, Negative Values & Full Suite Verification")
public class Step3EdgeCasesAndCoverageTest {

    @ParameterizedTest
    @CsvSource({
        "-10, 10, 10",
        "10, -10, 10",
        "10, 10, -10",
        "-20, -20, -20"
    })
    @DisplayName("Negative side lengths are converted to absolute positive values")
    void testNegativeSideInputs(int a, int b, int c) {
        Triangle tri = new Triangle(a, b, c);
        assertEquals(Math.abs(a), tri.getSideA(), "Side A must be normalized with Math.abs()");
        assertEquals(Math.abs(b), tri.getSideB(), "Side B must be normalized with Math.abs()");
        assertEquals(Math.abs(c), tri.getSideC(), "Side C must be normalized with Math.abs()");
        assertTrue(tri.isEquilateral(), "Equal absolute side lengths must classify as equilateral");
    }

    @Test
    @DisplayName("setSides(length, other) sets sideA and sideB to length, and sideC to other")
    void testSetTwoSides() {
        Triangle tri = new Triangle();
        tri.setSides(20, 30);

        assertEquals(20, tri.getSideA());
        assertEquals(20, tri.getSideB());
        assertEquals(30, tri.getSideC());
        assertTrue(tri.isIsosceles());
        assertFalse(tri.isEquilateral());
        assertFalse(tri.isScalene());
    }

    @Test
    @DisplayName("setSides(length) sets all three sides to the given absolute length")
    void testSetOneSide() {
        Triangle tri = new Triangle();
        tri.setSides(-15);

        assertEquals(15, tri.getSideA());
        assertEquals(15, tri.getSideB());
        assertEquals(15, tri.getSideC());
        assertTrue(tri.isEquilateral());
    }
}
