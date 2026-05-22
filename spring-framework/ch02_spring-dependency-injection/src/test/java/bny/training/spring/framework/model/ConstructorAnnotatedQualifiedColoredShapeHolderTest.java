package bny.training.spring.framework.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

public class ConstructorAnnotatedQualifiedColoredShapeHolderTest {

    private ColoredShape coloredShape;

    @BeforeEach
    void setUp() {
        coloredShape = new ColoredShape();
        coloredShape.setColor("pink");
        coloredShape.setShape("polygon");
    }

    // -------------------------------------------------------------------------
    // No-arg constructor tests
    // -------------------------------------------------------------------------

    @Test
    void testNoArgConstructor_defaultQuantityIsOne() {
        ConstructorAnnotatedQualifiedColoredShapeHolder holder =
                new ConstructorAnnotatedQualifiedColoredShapeHolder();
        assertEquals(1, holder.getQuantity());
    }

    @Test
    void testNoArgConstructor_defaultColoredShapeIsNotNull() {
        ConstructorAnnotatedQualifiedColoredShapeHolder holder =
                new ConstructorAnnotatedQualifiedColoredShapeHolder();
        assertNotNull(holder.getColoredShape());
    }

    @Test
    void testNoArgConstructor_toStringContainsDefaultQuantity() {
        ConstructorAnnotatedQualifiedColoredShapeHolder holder =
                new ConstructorAnnotatedQualifiedColoredShapeHolder();
        String result = holder.toString();
        assertTrue(result.startsWith("1 count of colored shape:"));
    }

    // -------------------------------------------------------------------------
    // Single-arg constructor (Qualifier) tests
    // -------------------------------------------------------------------------

    @Test
    void testQualifierConstructor_setsColoredShape() {
        ConstructorAnnotatedQualifiedColoredShapeHolder holder =
                new ConstructorAnnotatedQualifiedColoredShapeHolder(coloredShape);
        assertSame(coloredShape, holder.getColoredShape());
    }

    @Test
    void testQualifierConstructor_defaultQuantityRemainsOne() {
        ConstructorAnnotatedQualifiedColoredShapeHolder holder =
                new ConstructorAnnotatedQualifiedColoredShapeHolder(coloredShape);
        assertEquals(1, holder.getQuantity());
    }

    @Test
    void testQualifierConstructor_withNullColoredShape_doesNotThrow() {
        ConstructorAnnotatedQualifiedColoredShapeHolder holder =
                new ConstructorAnnotatedQualifiedColoredShapeHolder((ColoredShape) null);
        assertNull(holder.getColoredShape());
        assertEquals(1, holder.getQuantity());
    }

    // -------------------------------------------------------------------------
    // Two-arg constructor tests
    // -------------------------------------------------------------------------

    @Test
    void testTwoArgConstructor_setsColoredShapeAndQuantity() {
        ConstructorAnnotatedQualifiedColoredShapeHolder holder =
                new ConstructorAnnotatedQualifiedColoredShapeHolder(coloredShape, 5);
        assertSame(coloredShape, holder.getColoredShape());
        assertEquals(5, holder.getQuantity());
    }

    @Test
    void testTwoArgConstructor_withZeroQuantity() {
        ConstructorAnnotatedQualifiedColoredShapeHolder holder =
                new ConstructorAnnotatedQualifiedColoredShapeHolder(coloredShape, 0);
        assertEquals(0, holder.getQuantity());
        assertSame(coloredShape, holder.getColoredShape());
    }

    @Test
    void testTwoArgConstructor_withNegativeQuantity() {
        ConstructorAnnotatedQualifiedColoredShapeHolder holder =
                new ConstructorAnnotatedQualifiedColoredShapeHolder(coloredShape, -3);
        assertEquals(-3, holder.getQuantity());
    }

    @Test
    void testTwoArgConstructor_withNullColoredShape() {
        ConstructorAnnotatedQualifiedColoredShapeHolder holder =
                new ConstructorAnnotatedQualifiedColoredShapeHolder(null, 10);
        assertNull(holder.getColoredShape());
        assertEquals(10, holder.getQuantity());
    }

    // -------------------------------------------------------------------------
    // getColoredShape / setColoredShape tests
    // -------------------------------------------------------------------------

    @Test
    void testSetColoredShape_updatesValue() {
        ConstructorAnnotatedQualifiedColoredShapeHolder holder =
                new ConstructorAnnotatedQualifiedColoredShapeHolder();
        holder.setColoredShape(coloredShape);
        assertSame(coloredShape, holder.getColoredShape());
    }

    @Test
    void testSetColoredShape_withNull_setsNull() {
        ConstructorAnnotatedQualifiedColoredShapeHolder holder =
                new ConstructorAnnotatedQualifiedColoredShapeHolder(coloredShape, 2);
        holder.setColoredShape(null);
        assertNull(holder.getColoredShape());
    }

    @Test
    void testSetColoredShape_overwritesPreviousValue() {
        ConstructorAnnotatedQualifiedColoredShapeHolder holder =
                new ConstructorAnnotatedQualifiedColoredShapeHolder(coloredShape, 2);

        ColoredShape newShape = new ColoredShape();
        newShape.setColor("blue");
        newShape.setShape("circle");

        holder.setColoredShape(newShape);
        assertSame(newShape, holder.getColoredShape());
        assertNotSame(coloredShape, holder.getColoredShape());
    }

    // -------------------------------------------------------------------------
    // getQuantity / setQuantity tests
    // -------------------------------------------------------------------------

    @Test
    void testSetQuantity_updatesValue() {
        ConstructorAnnotatedQualifiedColoredShapeHolder holder =
                new ConstructorAnnotatedQualifiedColoredShapeHolder();
        holder.setQuantity(42);
        assertEquals(42, holder.getQuantity());
    }

    @Test
    void testSetQuantity_withZero() {
        ConstructorAnnotatedQualified