package bny.training.spring.framework.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

public class ConstructorAnnotatedColoredShapeHolderTest {

    private ColoredShape coloredShape;

    @BeforeEach
    void setUp() {
        coloredShape = new ColoredShape();
        coloredShape.setColor("Red");
        coloredShape.setShape("Circle");
    }

    @Test
    void testDefaultConstructorInitializesWithDefaultValues() {
        ConstructorAnnotatedColoredShapeHolder holder = new ConstructorAnnotatedColoredShapeHolder();
        assertNotNull(holder.getColoredShape());
        assertEquals(1, holder.getQuantity());
    }

    @Test
    void testDefaultConstructorColoredShapeIsNewInstance() {
        ConstructorAnnotatedColoredShapeHolder holder = new ConstructorAnnotatedColoredShapeHolder();
        ColoredShape defaultShape = holder.getColoredShape();
        assertNotNull(defaultShape);
    }

    @Test
    void testSingleArgConstructorSetsColoredShape() {
        ConstructorAnnotatedColoredShapeHolder holder = new ConstructorAnnotatedColoredShapeHolder(coloredShape);
        assertEquals(coloredShape, holder.getColoredShape());
    }

    @Test
    void testSingleArgConstructorDefaultQuantityIsOne() {
        ConstructorAnnotatedColoredShapeHolder holder = new ConstructorAnnotatedColoredShapeHolder(coloredShape);
        assertEquals(1, holder.getQuantity());
    }

    @Test
    void testSingleArgConstructorWithNullColoredShape() {
        ConstructorAnnotatedColoredShapeHolder holder = new ConstructorAnnotatedColoredShapeHolder((ColoredShape) null);
        assertNull(holder.getColoredShape());
        assertEquals(1, holder.getQuantity());
    }

    @Test
    void testTwoArgConstructorSetsColoredShapeAndQuantity() {
        ConstructorAnnotatedColoredShapeHolder holder = new ConstructorAnnotatedColoredShapeHolder(coloredShape, 5);
        assertEquals(coloredShape, holder.getColoredShape());
        assertEquals(5, holder.getQuantity());
    }

    @Test
    void testTwoArgConstructorWithZeroQuantity() {
        ConstructorAnnotatedColoredShapeHolder holder = new ConstructorAnnotatedColoredShapeHolder(coloredShape, 0);
        assertEquals(coloredShape, holder.getColoredShape());
        assertEquals(0, holder.getQuantity());
    }

    @Test
    void testTwoArgConstructorWithNegativeQuantity() {
        ConstructorAnnotatedColoredShapeHolder holder = new ConstructorAnnotatedColoredShapeHolder(coloredShape, -3);
        assertEquals(coloredShape, holder.getColoredShape());
        assertEquals(-3, holder.getQuantity());
    }

    @Test
    void testTwoArgConstructorWithNullColoredShape() {
        ConstructorAnnotatedColoredShapeHolder holder = new ConstructorAnnotatedColoredShapeHolder(null, 10);
        assertNull(holder.getColoredShape());
        assertEquals(10, holder.getQuantity());
    }

    @Test
    void testSetColoredShapeUpdatesValue() {
        ConstructorAnnotatedColoredShapeHolder holder = new ConstructorAnnotatedColoredShapeHolder();
        holder.setColoredShape(coloredShape);
        assertEquals(coloredShape, holder.getColoredShape());
    }

    @Test
    void testSetColoredShapeWithNull() {
        ConstructorAnnotatedColoredShapeHolder holder = new ConstructorAnnotatedColoredShapeHolder(coloredShape);
        holder.setColoredShape(null);
        assertNull(holder.getColoredShape());
    }

    @Test
    void testSetColoredShapeOverridesPreviousValue() {
        ConstructorAnnotatedColoredShapeHolder holder = new ConstructorAnnotatedColoredShapeHolder(coloredShape);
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
        ConstructorAnnotatedColoredShapeHolder holder = new ConstructorAnnotatedColoredShapeHolder();
        holder.setQuantity(10);
        assertEquals(10, holder.getQuantity());
    }

    @Test
    void testSetQuantityWithZero() {
        ConstructorAnnotatedColoredShapeHolder holder = new ConstructorAnnotatedColoredShapeHolder();
        holder.setQuantity(0);
        assertEquals(0, holder.getQuantity());
    }

    @Test
    void testSetQuantityWithNegativeValue() {
        ConstructorAnnotatedColoredShapeHolder holder = new ConstructorAnnotatedColoredShapeHolder();
        holder.setQuantity(-5);
        assertEquals(-5, holder.getQuantity());
    }

    @Test
    void testSetQuantityOverridesPreviousValue() {
        ConstructorAnnotatedColoredShapeHolder holder = new ConstructorAnnotatedColoredShapeHolder(coloredShape, 3);
        holder.setQuantity(7);
        assertEquals(7, holder.getQuantity());
    }

    @Test
    void testToStringContainsQuantity() {
        ConstructorAnnotatedColoredShapeHolder holder = new ConstructorAnnotatedColoredShapeHolder(coloredShape, 3);
        String result = holder.toString();
        assertTrue(result.contains("3"));
    }

    @Test
    void testToStringContainsColoredShapeInfo() {
        ConstructorAnnotatedColoredShapeHolder