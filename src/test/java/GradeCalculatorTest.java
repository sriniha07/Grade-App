import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class GradeCalculatorTest {

    @Test
    void testGradeA() {
        GradeCalculator g = new GradeCalculator();
        assertEquals("A", g.calculateGrade(95, 92, 90));
    }

    @Test
    void testGradeB() {
        GradeCalculator g = new GradeCalculator();
        assertEquals("B", g.calculateGrade(80, 78, 76));
    }

    @Test
    void testGradeC() {
        GradeCalculator g = new GradeCalculator();
        assertEquals("C", g.calculateGrade(60, 55, 50));
    }

    @Test
    void testFail() {
        GradeCalculator g = new GradeCalculator();
        assertEquals("Fail", g.calculateGrade(30, 40, 20));
    }
}