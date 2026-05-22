package bny.training.spring.framework.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SetterAnnotatedColoredShapeHolderTest {

    private SetterAnnotatedColoredShapeHolder holder;

    @BeforeEach
    void setUp() {
        holder = new SetterAnnotatedColoredShapeHolder();
    }

    // -------------------------------------------------------------------------
    // Constructor tests
    // -------------------------------------------------------------------------

    @Test
    void testNoArgConstructor_defaultQuantityIsOne() {
        SetterAnnotatedColoredShapeHolder h = new SetterAnnotatedColoredShapeHolder();
        assertEquals(1, h.getQuantity());
    }

    @Test
    void testNoArgConstructor_defaultColoredShapeIsNotNull() {
        SetterAnnotatedColoredShapeHolder h = new SetterAnnotatedColoredShapeHolder();
        assertNotNull(h.getColoredShape());
    }

    @Test
    void testParameterizedConstructor_setsColoredShapeAndQuantity() {
        ColoredShape cs = new ColoredShape();
        cs.setColor("Red");
        cs.setShape("Circle");

        SetterAnnotatedColoredShapeHolder h = new SetterAnnotatedColoredShapeHolder(cs, 5);

        assertSame(cs, h.getColoredShape());
        assertEquals(5, h.getQuantity());
    }

    @Test
    void testParameterizedConstructor_withZeroQuantity() {
        ColoredShape cs = new ColoredShape();
        SetterAnnotatedColoredShapeHolder h = new SetterAnnotatedColoredShapeHolder(cs, 0);
        assertEquals(0, h.getQuantity());
        assertSame(cs, h.getColoredShape());
    }

    @Test
    void testParameterizedConstructor_withNegativeQuantity() {
        ColoredShape cs = new ColoredShape();
        SetterAnnotatedColoredShapeHolder h = new SetterAnnotatedColoredShapeHolder(cs, -3);
        assertEquals(-3, h.getQuantity());
    }

    // -------------------------------------------------------------------------
    // getColoredShape / setColoredShape tests
    // -------------------------------------------------------------------------

    @Test
    void testSetColoredShape_updatesColoredShape() {
        ColoredShape cs = new ColoredShape();
        cs.setColor("Blue");
        cs.setShape("Square");

        holder.setColoredShape(cs);

        assertSame(cs, holder.getColoredShape());
    }

    @Test
    void testSetColoredShape_replacesExistingColoredShape() {
        ColoredShape first = new ColoredShape();
        first.setColor("Green");
        holder.setColoredShape(first);

        ColoredShape second = new ColoredShape();
        second.setColor("Yellow");
        holder.setColoredShape(second);

        assertSame(second, holder.getColoredShape());
        assertEquals("Yellow", holder.getColoredShape().getColor());
    }

    @Test
    void testSetColoredShape_withNull_setsNull() {
        holder.setColoredShape(null);
        assertNull(holder.getColoredShape());
    }

    @Test
    void testGetColoredShape_returnsColoredShapeSetViaParameterizedConstructor() {
        ColoredShape cs = new ColoredShape();
        cs.setColor("Purple");
        cs.setShape("Triangle");

        SetterAnnotatedColoredShapeHolder h = new SetterAnnotatedColoredShapeHolder(cs, 2);

        assertEquals("Purple", h.getColoredShape().getColor());
        assertEquals("Triangle", h.getColoredShape().getShape());
    }

    // -------------------------------------------------------------------------
    // getQuantity / setQuantity tests
    // -------------------------------------------------------------------------

    @Test
    void testSetQuantity_updatesQuantity() {
        holder.setQuantity(10);
        assertEquals(10, holder.getQuantity());
    }

    @Test
    void testSetQuantity_withZero() {
        holder.setQuantity(0);
        assertEquals(0, holder.getQuantity());
    }

    @Test
    void testSetQuantity_withNegativeValue() {
        holder.setQuantity(-100);
        assertEquals(-100, holder.getQuantity());
    }

    @Test
    void testSetQuantity_withLargeValue() {
        holder.setQuantity(Integer.MAX_VALUE);
        assertEquals(Integer.MAX_VALUE, holder.getQuantity());
    }

    @Test
    void testSetQuantity_overwritesPreviousValue() {
        holder.setQuantity(5);
        holder.setQuantity(99);
        assertEquals(99, holder.getQuantity());
    }

    // -------------------------------------------------------------------------
    // toString tests
    // -------------------------------------------------------------------------

    @Test
    void testToString_containsQuantity() {
        holder.setQuantity(7);
        String result = holder.toString();
        assertTrue(result.contains("7"), "toString should contain the quantity");
    }

    @Test
    void testToString_containsColoredShapeSection() {
        String result = holder.toString();
        assertTrue(result.contains("count of colored shape:"), "toString should contain 'count of colored shape:'");
    }

    @Test
    void testToString_defaultQuantityIsOne() {
        String result = holder.toString();
        assertTrue(result.startsWith("1 count of colored shape:"), "toString should start with '1 count of colored shape:'");
    }

    @Test
    void testToString_reflectsUpdatedQuantity() {
        holder.setQuantity(42);
        String result = holder.toString();
        assertTrue(result.startsWith("42 count of colored shape:"), "toString should reflect updated quantity 42");
    }

    @Test
    void testToString_withParameterizedConstructor() {
        ColoredShape cs = new ColoredShape();
        cs.setColor("Red");
        cs.setShape("Circle");