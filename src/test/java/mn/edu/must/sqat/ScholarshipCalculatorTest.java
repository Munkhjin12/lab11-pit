package mn.edu.must.sqat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ScholarshipCalculatorTest {

    private final ScholarshipCalculator calc = new ScholarshipCalculator();

    @Test
    void letterGradeReturnsTheLetterForEachRange() {
        assertEquals("A", calc.letterGrade(95));
        assertEquals("B", calc.letterGrade(85));
        assertEquals("C", calc.letterGrade(75));
        assertEquals("D", calc.letterGrade(65));
        assertEquals("F", calc.letterGrade(30));
    }

    @Test
    void letterGradeRejectsOutOfRangeScores() {
        assertThrows(IllegalArgumentException.class, () -> calc.letterGrade(-1));
        assertThrows(IllegalArgumentException.class, () -> calc.letterGrade(101));
    }

    @Test
    void gpaAveragesGradePoints() {
        assertEquals(3.5, calc.gpa(new double[]{95, 85}));
        assertEquals(1.5, calc.gpa(new double[]{75, 65}));
        assertEquals(0.0, calc.gpa(new double[]{40}));
    }

    @Test
    void gpaRequiresAtLeastOneScore() {
        assertThrows(IllegalArgumentException.class, () -> calc.gpa(null));
        assertThrows(IllegalArgumentException.class, () -> calc.gpa(new double[]{}));
    }

    @Test
    void scholarshipReturnsTheApplicablePercentage() {
        assertEquals(100, calc.scholarship(3.9, 16, false));
        assertEquals(70, calc.scholarship(3.5, 13, false));
        assertEquals(50, calc.scholarship(3.1, 5, false));
        assertEquals(0, calc.scholarship(2.0, 1, false));
        assertEquals(0, calc.scholarship(4.0, 20, true));
    }

    @Test
    void scholarshipRejectsInvalidInputs() {
        assertThrows(IllegalArgumentException.class, () -> calc.scholarship(4.1, 10, false));
        assertThrows(IllegalArgumentException.class, () -> calc.scholarship(3.0, -1, false));
    }

    @ParameterizedTest(name = "score {0} gives {1}")
    @CsvSource({
        "0, F", "59.99, F", "60, D", "69.99, D", "70, C",
        "79.99, C", "80, B", "89.99, B", "90, A", "100, A"
    })
    void letterGradeIncludesEachLowerBoundary(double score, String expected) {
        assertEquals(expected, calc.letterGrade(score));
    }

    @ParameterizedTest(name = "score {0} gives {1} grade points")
    @CsvSource({"95, 4", "85, 3", "75, 2", "65, 1", "40, 0"})
    void gpaMapsEachLetterToItsPoints(double score, double expected) {
        assertEquals(expected, calc.gpa(new double[]{score}));
    }

    @Test
    void scholarshipAwardsFullRateAtBothMinimums() {
        assertEquals(100, calc.scholarship(3.8, 15, false));
    }

    @ParameterizedTest(name = "GPA {0} and {1} credits give {2} percent")
    @CsvSource({
        "3.79, 15, 70", "3.8, 14, 70",
        "3.4, 12, 70",  "3.39, 12, 50", "3.4, 11, 50",
        "3.0, 0, 50",   "2.99, 15, 0",
        "0.0, 0, 0",    "4.0, 15, 100"
    })
    void scholarshipAppliesThresholdsIndependently(double gpa, int credits, int expected) {
        assertEquals(expected, calc.scholarship(gpa, credits, false));
    }

    @Test
    void scholarshipRejectsNegativeGpa() {
        assertThrows(IllegalArgumentException.class, () -> calc.scholarship(-0.01, 15, false));
    }
}
