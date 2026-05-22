package bny.training.spring.framework.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DIConfigurationTest {

    private DIConfiguration diConfiguration;

    @BeforeEach
    void setUp() {
        diConfiguration = new DIConfiguration();
    }

    // Tests for myColoredShape()

    @Test
    void testMyColoredShape_returnsNonNull() {
        ColoredShape result = diConfiguration.myColoredShape();
        assertNotNull(result);
    }

    @Test
    void testMyColoredShape_returnsCorrectColor() {
        ColoredShape result = diConfiguration.myColoredShape();
        assertEquals("teal", result.getColor());
    }

    @Test
    void testMyColoredShape_returnsCorrectShape() {
        ColoredShape result = diConfiguration.myColoredShape();
        assertEquals("trapezoid", result.getShape());
    }

    @Test
    void testMyColoredShape_returnsNewInstanceEachCall() {
        ColoredShape first = diConfiguration.myColoredShape();
        ColoredShape second = diConfiguration.myColoredShape();
        assertNotSame(first, second);
    }

    // Tests for myColoredShapeHolder()

    @Test
    void testMyColoredShapeHolder_returnsNonNull() {
        ColoredShapeHolder result = diConfiguration.myColoredShapeHolder();
        assertNotNull(result);
    }

    @Test
    void testMyColoredShapeHolder_hasCorrectQuantity() {
        ColoredShapeHolder result = diConfiguration.myColoredShapeHolder();
        assertEquals(10, result.getQuantity());
    }

    @Test
    void testMyColoredShapeHolder_hasCorrectColoredShape() {
        ColoredShapeHolder result = diConfiguration.myColoredShapeHolder();
        assertNotNull(result.getColoredShape());
        assertEquals("teal", result.getColoredShape().getColor());
        assertEquals("trapezoid", result.getColoredShape().getShape());
    }

    @Test
    void testMyColoredShapeHolder_returnsNewInstanceEachCall() {
        ColoredShapeHolder first = diConfiguration.myColoredShapeHolder();
        ColoredShapeHolder second = diConfiguration.myColoredShapeHolder();
        assertNotSame(first, second);
    }

    // Tests for mySecondColoredShapeHolder()

    @Test
    void testMySecondColoredShapeHolder_returnsNonNull() {
        ColoredShapeHolder result = diConfiguration.mySecondColoredShapeHolder();
        assertNotNull(result);
    }

    @Test
    void testMySecondColoredShapeHolder_hasCorrectQuantity() {
        ColoredShapeHolder result = diConfiguration.mySecondColoredShapeHolder();
        assertEquals(7, result.getQuantity());
    }

    @Test
    void testMySecondColoredShapeHolder_hasCorrectColoredShape() {
        ColoredShapeHolder result = diConfiguration.mySecondColoredShapeHolder();
        assertNotNull(result.getColoredShape());
        assertEquals("pink", result.getColoredShape().getColor());
        assertEquals("polygon", result.getColoredShape().getShape());
    }

    @Test
    void testMySecondColoredShapeHolder_returnsNewInstanceEachCall() {
        ColoredShapeHolder first = diConfiguration.mySecondColoredShapeHolder();
        ColoredShapeHolder second = diConfiguration.mySecondColoredShapeHolder();
        assertNotSame(first, second);
    }

    @Test
    void testMySecondColoredShapeHolder_coloredShapeIsDistinctFromFirstHolder() {
        ColoredShapeHolder first = diConfiguration.myColoredShapeHolder();
        ColoredShapeHolder second = diConfiguration.mySecondColoredShapeHolder();
        assertNotEquals(first.getColoredShape().getColor(), second.getColoredShape().getColor());
        assertNotEquals(first.getColoredShape().getShape(), second.getColoredShape().getShape());
    }

    @Test
    void testMySecondColoredShapeHolder_quantityDiffersFromFirstHolder() {
        ColoredShapeHolder first = diConfiguration.myColoredShapeHolder();
        ColoredShapeHolder second = diConfiguration.mySecondColoredShapeHolder();
        assertNotEquals(first.getQuantity(), second.getQuantity());
    }

    // Cross-bean consistency tests

    @Test
    void testColoredShapeInHolder_matchesStandaloneBean() {
        ColoredShape standalone = diConfiguration.myColoredShape();
        ColoredShapeHolder holder = diConfiguration.myColoredShapeHolder();
        assertEquals(standalone.getColor(), holder.getColoredShape().getColor());
        assertEquals(standalone.getShape(), holder.getColoredShape().getShape());
    }

    @Test
    void testBothHolders_haveDistinctQuantities() {
        ColoredShapeHolder tealHolder = diConfiguration.myColoredShapeHolder();
        ColoredShapeHolder pinkHolder = diConfiguration.mySecondColoredShapeHolder();
        assertEquals(10, tealHolder.getQuantity());
        assertEquals(7, pinkHolder.getQuantity());
        assertNotEquals(tealHolder.getQuantity(), pinkHolder.getQuantity());
    }
}