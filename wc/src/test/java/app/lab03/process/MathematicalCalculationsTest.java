package app.lab03.process;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * Тесты для класса MathematicalCalculations.
 *
 * Область состоит из трёх частей:
 *  1. (x>=0, y<=0): x^2+y^2 <= (R/2)^2
 *  2. (x<=0, y<=0): y >= -x/2 - R/2
 *  3. (x<=0, y>=0): x >= -R и y <= R/2
 */
@DisplayName("Тесты проверки попадания точки в область")
class MathematicalCalculationsTest {

    private MathematicalCalculations calc;

    @BeforeEach
    void setUp() {
        calc = new MathematicalCalculations();
    }

    // (x>=0, y<=0): x^2+y^2 <= (R/2)^2
    @Nested
    @DisplayName("(x >= 0, y <= 0)")
    class QuarterCircleTests {

        @ParameterizedTest(name = "{index}: ({0}, {1}), R={2} -> {3}")
        @CsvSource({
                "0.5, -0.5, 2, true",
                "1.1, 0, 2, false",
                "0, -1.1, 2, false",
                "1, -1, 4, true"
        })
        @DisplayName("Проверка четверти круга")
        void quarterCircle(float x, float y, float r, boolean expected) {
            assertEquals(expected, calc.ifHits(x, y, r));
        }
    }

    // (x<=0, y<=0): y >= -x/2 - R/2
    @Nested
    @DisplayName("(x <= 0, y <= 0)")
    class TriangleTests {

        @ParameterizedTest(name = "{index}: ({0}, {1}), R={2} -> {3}")
        @CsvSource({
                "-1, -0.2, 2, true",
                "-1, -0.9, 2, false",
                "-3, 0, 2, false"
        })
        @DisplayName("Проверка треугольника")
        void triangle(float x, float y, float r, boolean expected) {
            assertEquals(expected, calc.ifHits(x, y, r));
        }
    }

    // (x<=0, y>=0): x >= -R и y <= R/2
    @Nested
    @DisplayName("(x <= 0, y >= 0)")
    class RectangleTests {

        @ParameterizedTest(name = "{index}: ({0}, {1}), R={2} -> {3}")
        @CsvSource({
                "-1, 0.5, 2, true",
                "-2, 0.5, 2, true",
                "-1, 1, 2, true",
                "-2.1, 0.5, 2, false",
                "-1, 1.1, 2, false"
        })
        @DisplayName("Проверка прямоугольника")
        void rectangle(float x, float y, float r, boolean expected) {
            assertEquals(expected, calc.ifHits(x, y, r));
        }
    }

    @Nested
    @DisplayName("(x > 0, y > 0) — всегда промах")
    class FirstQuadrantTests {

        @ParameterizedTest(name = "{index}: ({0}, {1}), R={2}")
        @CsvSource({
                "1, 1, 2",
                "0.1, 0.1, 2"
        })
        @DisplayName("Проверка I квадранта")
        void firstQuadrant(float x, float y, float r) {
            assertEquals(false, calc.ifHits(x, y, r));
        }
    }

    @Nested
    @DisplayName("Граничные случаи")
    class EdgeCaseTests {

        @ParameterizedTest(name = "{index}: ({0}, {1}), R={2} -> {3}")
        @CsvSource({
                "0, -0.1, 0, false",
                "0, 0, -2, true",
                "1, 0, 2, true",
                "0, 1, 2, true",
                "-1, 0, 1, true",
                "-2, 1, 2, true",
                "-2, -0.0001, 2, false",
                "0, -1, 2, true"
        })
        @DisplayName("Проверка граничных случаев")
        void edgeCases(float x, float y, float r, boolean expected) {
            assertEquals(expected, calc.ifHits(x, y, r));
        }
    }
}