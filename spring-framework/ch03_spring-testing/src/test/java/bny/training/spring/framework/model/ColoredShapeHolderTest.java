package bny.training.spring.framework.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ColoredShapeHolderTest {

    private ColoredShapeHolder defaultHolder;
    private ColoredShape coloredShape;

    @BeforeEach
    void setUp() {
        defaultHolder = new ColoredShapeHolder();
        coloredShape = new ColoredShape();
    }

    // --- Constructor Tests ---

    @Test
    void testNoArgConstructor_defaultQuantityIsOne() {
        ColoredShapeHolder holder = new ColoredShapeHolder();
        assertEquals(1, holder.getQuantity());
    }

    @Test
    void testNoArgConstructor_defaultColoredShapeIsNotNull() {
        ColoredShapeHolder holder = new ColoredShapeHolder();
        assertNotNull(holder.getColoredShape());
    }

    @Test
    void testParameterizedConstructor_setsColoredShapeAndQuantity() {
        ColoredShape shape = new ColoredShape();
        shape.setColor("Red");
        shape.setShape("Circle");
        ColoredShapeHolder holder = new ColoredShapeHolder(shape, 5);
        assertEquals(5, holder.getQuantity());
        assertSame(shape, holder.getColoredShape());
    }

    @Test
    void testParameterizedConstructor_withZeroQuantity() {
        ColoredShape shape = new ColoredShape();
        ColoredShapeHolder holder = new ColoredShapeHolder(shape, 0);
        assertEquals(0, holder.getQuantity());
        assertSame(shape, holder.getColoredShape());
    }

    @Test
    void testParameterizedConstructor_withNegativeQuantity() {
        ColoredShape shape = new ColoredShape();
        ColoredShapeHolder holder = new ColoredShapeHolder(shape, -3);
        assertEquals(-3, holder.getQuantity());
    }

    // --- getColoredShape / setColoredShape Tests ---

    @Test
    void testSetColoredShape_updatesColoredShape() {
        ColoredShape newShape = new ColoredShape();
        newShape.setColor("Blue");
        newShape.setShape("Square");
        defaultHolder.setColoredShape(newShape);
        assertSame(newShape, defaultHolder.getColoredShape());
    }

    @Test
    void testSetColoredShape_toNull_returnsNull() {
        defaultHolder.setColoredShape(null);
        assertNull(defaultHolder.getColoredShape());
    }

    @Test
    void testGetColoredShape_returnsInitialNonNullDefault() {
        assertNotNull(defaultHolder.getColoredShape());
    }

    @Test
    void testSetColoredShape_replacesExistingShape() {
        ColoredShape firstShape = new ColoredShape();
        firstShape.setColor("Green");
        defaultHolder.setColoredShape(firstShape);

        ColoredShape secondShape = new ColoredShape();
        secondShape.setColor("Yellow");
        defaultHolder.setColoredShape(secondShape);

        assertSame(secondShape, defaultHolder.getColoredShape());
        assertEquals("Yellow", defaultHolder.getColoredShape().getColor());
    }

    // --- getQuantity / setQuantity Tests ---

    @Test
    void testSetQuantity_updatesQuantity() {
        defaultHolder.setQuantity(10);
        assertEquals(10, defaultHolder.getQuantity());
    }

    @Test
    void testSetQuantity_toZero() {
        defaultHolder.setQuantity(0);
        assertEquals(0, defaultHolder.getQuantity());
    }

    @Test
    void testSetQuantity_toNegativeValue() {
        defaultHolder.setQuantity(-5);
        assertEquals(-5, defaultHolder.getQuantity());
    }

    @Test
    void testSetQuantity_toLargeValue() {
        defaultHolder.setQuantity(Integer.MAX_VALUE);
        assertEquals(Integer.MAX_VALUE, defaultHolder.getQuantity());
    }

    @Test
    void testDefaultQuantity_isOne() {
        assertEquals(1, defaultHolder.getQuantity());
    }

    // --- toString Tests ---

    @Test
    void testToString_containsQuantity() {
        defaultHolder.setQuantity(3);
        String result = defaultHolder.toString();
        assertTrue(result.contains("3"));
    }

    @Test
    void testToString_containsColoredShapeSection() {
        defaultHolder.setQuantity(2);
        String result = defaultHolder.toString();
        assertTrue(result.contains("count of colored shape:"));
        assertTrue(result.contains("["));
        assertTrue(result.contains("]"));
    }

    @Test
    void testToString_formatMatchesExpectedPattern() {
        ColoredShape shape = new ColoredShape();
        ColoredShapeHolder holder = new ColoredShapeHolder(shape, 7);
        String result = holder.toString();
        String expected = "7 count of colored shape: [ " + shape + " ]";
        assertEquals(expected, result);
    }

    @Test
    void testToString_withZeroQuantity() {
        defaultHolder.setQuantity(0);
        String result = defaultHolder.toString();
        assertTrue(result.startsWith("0"));
    }

    @Test
    void testToString_withCustomColoredShape() {
        ColoredShape shape = new ColoredShape();
        shape.setColor("Purple");
        shape.setShape("Triangle");
        ColoredShapeHolder holder = new ColoredShapeHolder(shape, 4);
        String result = holder.toString();
        assertTrue(result.contains("4"));
        assertTrue(result.contains("count of colored shape:"));
        assertTrue(result.contains(shape.toString()));
    }

    @Test
    void testToString_withNullColoredShape() {
        defaultHolder.setColoredShape(null);
        defaultHolder.setQuantity(1);
        String result = defaultHolder.