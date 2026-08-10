package sqa.lab;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.stream.Stream;
import org.junit.jupiter.params.provider.Arguments;

class QuadraticEquationTest {

    private final QuadraticEquation qe = new QuadraticEquation();

    // ========== Lab 6.1 Limited Entry Decision Table ==========
    @ParameterizedTest(name = "LEDT TC{index}: a={0}, b={1}, c={2} → {3}")
    @CsvSource({
            // a=0 → NOT_QUADRATIC
            "0, 5, 10, NOT_QUADRATIC",
            "0, 0, 0, NOT_QUADRATIC",
            "0, 50, 50, NOT_QUADRATIC",

            // D > 0 → REAL_ROOTS
            "1, 5, 6, REAL_ROOTS",
            "1, 10, 1, REAL_ROOTS",
            "2, 8, 6, REAL_ROOTS",

            // D = 0 → EQUAL_ROOTS
            "1, 4, 4, EQUAL_ROOTS",
            "2, 0, 0, EQUAL_ROOTS",
            "5, 20, 20, EQUAL_ROOTS",

            // D < 0 → IMAGINARY_ROOTS
            "1, 2, 3, IMAGINARY_ROOTS",
            "1, 0, 1, IMAGINARY_ROOTS",
            "3, 1, 2, IMAGINARY_ROOTS",
            "4, 5, 10, IMAGINARY_ROOTS"
    })
    void testDetermineRootNature_LEDT(int a, int b, int c, RootNature expected) {
        RootNature actual = qe.determineRootNature(a, b, c);
        assertEquals(expected, actual);
    }

    // ========== Lab 6.2 Extended Entry Decision Table ==========
    @ParameterizedTest(name = "EEDT TC{index}: a={0}, b={1}, c={2} → {3}")
    @MethodSource("eedtTestCases")
    void testDetermineRootNature_EEDT(int a, int b, int c, RootNature expected) {
        RootNature actual = qe.determineRootNature(a, b, c);
        assertEquals(expected, actual);
    }

    static Stream<Arguments> eedtTestCases() {
        return Stream.of(
                // a = 0
                Arguments.of(0, 5, 10, RootNature.NOT_QUADRATIC),
                Arguments.of(0, 0, 0, RootNature.NOT_QUADRATIC),

                // a ≠ 0 และ D > 0
                Arguments.of(1, 5, 6, RootNature.REAL_ROOTS),
                Arguments.of(1, 10, 1, RootNature.REAL_ROOTS),

                // a ≠ 0 และ D = 0
                Arguments.of(1, 4, 4, RootNature.EQUAL_ROOTS),
                Arguments.of(2, 0, 0, RootNature.EQUAL_ROOTS),
                Arguments.of(5, 20, 20, RootNature.EQUAL_ROOTS),

                // a ≠ 0 และ D < 0
                Arguments.of(1, 2, 3, RootNature.IMAGINARY_ROOTS),
                Arguments.of(1, 0, 1, RootNature.IMAGINARY_ROOTS),
                Arguments.of(3, 1, 2, RootNature.IMAGINARY_ROOTS)
        );
    }
}