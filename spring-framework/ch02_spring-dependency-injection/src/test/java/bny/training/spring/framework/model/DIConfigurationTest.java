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
    void myColoredShape_returnsNonNullColoredShape() {
        ColoredShape result = diConfiguration.myColoredShape();
        assertNotNull(result);
    }

    @Test
    void myColoredShape_returnsColoredShapeWithColorTeal() {
        ColoredShape result = diConfiguration.myColoredShape();
        assertNotNull(result);
        assertEquals("teal", result.getColor());
    }

    @Test
    void myColoredShape_returnsColoredShapeWithShapeTrapezoid() {
        ColoredShape result = diConfiguration.myColoredShape();
        assertNotNull(result);
        assertEquals("trapezoid", result.getShape());
    }

    @Test
    void myColoredShape_returnsDifferentInstancesOnMultipleCalls() {
        ColoredShape first = diConfiguration.myColoredShape();
        ColoredShape second = diConfiguration.myColoredShape();
        assertNotNull(first);
        assertNotNull(second);
        assertNotSame(first, second);
    }

    // Tests for myColoredShapeHolder()

    @Test
    void myColoredShapeHolder_returnsNonNullHolder() {
        ColoredShapeHolder result = diConfiguration.myColoredShapeHolder();
        assertNotNull(result);
    }

    @Test
    void myColoredShapeHolder_holderContainsTealTrapezoid() {
        ColoredShapeHolder result = diConfiguration.myColoredShapeHolder();
        assertNotNull(result);
        ColoredShape shape = result.getColoredShape();
        assertNotNull(shape);
        assertEquals("teal", shape.getColor());
        assertEquals("trapezoid", shape.getShape());
    }

    @Test
    void myColoredShapeHolder_holderHasQuantityTen() {
        ColoredShapeHolder result = diConfiguration.myColoredShapeHolder();
        assertNotNull(result);
        assertEquals(10, result.getQuantity());
    }

    @Test
    void myColoredShapeHolder_returnsDifferentInstancesOnMultipleCalls() {
        ColoredShapeHolder first = diConfiguration.myColoredShapeHolder();
        ColoredShapeHolder second = diConfiguration.myColoredShapeHolder();
        assertNotNull(first);
        assertNotNull(second);
        assertNotSame(first, second);
    }

    // Tests for otherColoredShapeHolder()

    @Test
    void otherColoredShapeHolder_returnsNonNullHolder() {
        ColoredShapeHolder result = diConfiguration.otherColoredShapeHolder();
        assertNotNull(result);
    }

    @Test
    void otherColoredShapeHolder_holderContainsRedRectangle() {
        ColoredShapeHolder result = diConfiguration.otherColoredShapeHolder();
        assertNotNull(result);
        ColoredShape shape = result.getColoredShape();
        assertNotNull(shape);
        assertInstanceOf(RedRectangle.class, shape);
    }

    @Test
    void otherColoredShapeHolder_holderHasQuantityTen() {
        ColoredShapeHolder result = diConfiguration.otherColoredShapeHolder();
        assertNotNull(result);
        assertEquals(10, result.getQuantity());
    }

    @Test
    void otherColoredShapeHolder_redRectangleHasCorrectColorAndShape() {
        ColoredShapeHolder result = diConfiguration.otherColoredShapeHolder();
        assertNotNull(result);
        ColoredShape shape = result.getColoredShape();
        assertNotNull(shape);
        assertEquals("red", shape.getColor());
        assertEquals("rectangle", shape.getShape());
    }

    @Test
    void otherColoredShapeHolder_returnsDifferentInstancesOnMultipleCalls() {
        ColoredShapeHolder first = diConfiguration.otherColoredShapeHolder();
        ColoredShapeHolder second = diConfiguration.otherColoredShapeHolder();
        assertNotNull(first);
        assertNotNull(second);
        assertNotSame(first, second);
    }

    // Cross-bean tests

    @Test
    void myColoredShapeHolder_andOtherColoredShapeHolder_haveDistinctShapes() {
        ColoredShapeHolder tealHolder = diConfiguration.myColoredShapeHolder();
        ColoredShapeHolder redHolder = diConfiguration.otherColoredShapeHolder();

        assertNotNull(tealHolder);
        assertNotNull(redHolder);

        ColoredShape tealShape = tealHolder.getColoredShape();
        ColoredShape redShape = redHolder.getColoredShape();

        assertNotNull(tealShape);
        assertNotNull(redShape);

        assertNotEquals(tealShape.getColor(), redShape.getColor());
        assertNotEquals(tealShape.getShape(), redShape.getShape());
    }

    @Test
    void myColoredShapeHolder_andOtherColoredShapeHolder_haveSameQuantity() {
        ColoredShapeHolder tealHolder = diConfiguration.myColoredShapeHolder();
        ColoredShapeHolder redHolder = diConfiguration.otherColoredShapeHolder();

        assertNotNull(tealHolder);
        assertNotNull(redHolder);

        assertEquals(tealHolder.getQuantity(), redHolder.getQuantity());
        assertEquals(10, tealHolder.getQuantity());
        assertEquals(10, redHolder.getQuantity());
    }
}