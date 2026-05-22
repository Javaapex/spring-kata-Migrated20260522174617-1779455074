package bny.training.spring.framework.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ColoredShapeHolderTest {

    private ColoredShape coloredShape;

    @BeforeEach
    void setUp() {
        coloredShape = new ColoredShape();
        coloredShape.setColor("Red");
        coloredShape.setShape("Circle");
    }

    @Test
    void testDefaultConstructorSetsDefaultQuantityToOne() {
        ColoredShapeHolder holder = new ColoredShapeHolder();
        assertEquals(1, holder.getQuantity());
    }

    @Test
    void testDefaultConstructorInitializesColoredShapeAsNonNull() {
        ColoredShapeHolder holder = new ColoredShapeHolder();
        assertNotNull(holder.getColoredShape());
    }

    @Test
    void testDefaultConstructorColoredShapeIsDefaultInstance() {
        ColoredShapeHolder holder = new ColoredShapeHolder();
        ColoredShape defaultShape = holder.getColoredShape();
        assertNotNull(defaultShape);
    }

    @Test
    void testParameterizedConstructorSetsColoredShape() {
        ColoredShapeHolder holder = new ColoredShapeHolder(coloredShape, 5);
        assertEquals(coloredShape, holder.getColoredShape());
    }

    @Test
    void testParameterizedConstructorSetsQuantity() {
        ColoredShapeHolder holder = new ColoredShapeHolder(coloredShape, 5);
        assertEquals(5, holder.getQuantity());
    }

    @Test
    void testParameterizedConstructorWithZeroQuantity() {
        ColoredShapeHolder holder = new ColoredShapeHolder(coloredShape, 0);
        assertEquals(0, holder.getQuantity());
    }

    @Test
    void testParameterizedConstructorWithNegativeQuantity() {
        ColoredShapeHolder holder = new ColoredShapeHolder(coloredShape, -3);
        assertEquals(-3, holder.getQuantity());
    }

    @Test
    void testParameterizedConstructorWithNullColoredShape() {
        ColoredShapeHolder holder = new ColoredShapeHolder(null, 2);
        assertNull(holder.getColoredShape());
        assertEquals(2, holder.getQuantity());
    }

    @Test
    void testSetColoredShapeUpdatesValue() {
        ColoredShapeHolder holder = new ColoredShapeHolder();
        holder.setColoredShape(coloredShape);
        assertEquals(coloredShape, holder.getColoredShape());
    }

    @Test
    void testSetColoredShapeWithNull() {
        ColoredShapeHolder holder = new ColoredShapeHolder(coloredShape, 3);
        holder.setColoredShape(null);
        assertNull(holder.getColoredShape());
    }

    @Test
    void testSetColoredShapeReplacesExistingShape() {
        ColoredShapeHolder holder = new ColoredShapeHolder(coloredShape, 3);
        ColoredShape newShape = new ColoredShape();
        newShape.setColor("Blue");
        newShape.setShape("Square");
        holder.setColoredShape(newShape);
        assertEquals(newShape, holder.getColoredShape());
        assertEquals("Blue", holder.getColoredShape().getColor());
        assertEquals("Square", holder.getColoredShape().getShape());
    }

    @Test
    void testSetQuantityUpdatesValue() {
        ColoredShapeHolder holder = new ColoredShapeHolder();
        holder.setQuantity(10);
        assertEquals(10, holder.getQuantity());
    }

    @Test
    void testSetQuantityWithZero() {
        ColoredShapeHolder holder = new ColoredShapeHolder(coloredShape, 5);
        holder.setQuantity(0);
        assertEquals(0, holder.getQuantity());
    }

    @Test
    void testSetQuantityWithNegativeValue() {
        ColoredShapeHolder holder = new ColoredShapeHolder();
        holder.setQuantity(-1);
        assertEquals(-1, holder.getQuantity());
    }

    @Test
    void testSetQuantityWithLargeValue() {
        ColoredShapeHolder holder = new ColoredShapeHolder();
        holder.setQuantity(Integer.MAX_VALUE);
        assertEquals(Integer.MAX_VALUE, holder.getQuantity());
    }

    @Test
    void testToStringContainsQuantity() {
        ColoredShapeHolder holder = new ColoredShapeHolder(coloredShape, 7);
        String result = holder.toString();
        assertTrue(result.contains("7"));
    }

    @Test
    void testToStringContainsCountLabel() {
        ColoredShapeHolder holder = new ColoredShapeHolder(coloredShape, 3);
        String result = holder.toString();
        assertTrue(result.contains("count of colored shape"));
    }

    @Test
    void testToStringFormat() {
        ColoredShapeHolder holder = new ColoredShapeHolder(coloredShape, 4);
        String result = holder.toString();
        assertTrue(result.startsWith("4"));
        assertTrue(result.contains("[ "));
        assertTrue(result.contains(" ]"));
    }

    @Test
    void testToStringWithDefaultConstructor() {
        ColoredShapeHolder holder = new ColoredShapeHolder();
        String result = holder.toString();
        assertTrue(result.startsWith("1"));
        assertTrue(result.contains("count of colored shape"));
    }

    @Test
    void testToStringWithNullColoredShape() {
        ColoredShapeHolder holder = new ColoredShapeHolder(null, 2);
        String result = holder.toString();
        assertTrue(result.contains("2"));
        assertTrue(result.contains("null"));
    }

    @Test
    void testGetQuantityAfterMultipleSetCalls() {
        ColoredShapeHolder holder = new ColoredShapeHolder();