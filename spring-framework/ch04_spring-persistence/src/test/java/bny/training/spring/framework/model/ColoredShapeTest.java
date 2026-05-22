package bny.training.spring.framework.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ColoredShapeTest {

    @Test
    void testNoArgConstructorDefaultValues() {
        ColoredShape shape = new ColoredShape();
        assertEquals("green", shape.getColor());
        assertEquals("circle", shape.getShape());
        assertNull(shape.getId());
    }

    @Test
    void testTwoArgConstructorWithNonNullValues() {
        ColoredShape shape = new ColoredShape("red", "square");
        assertEquals("red", shape.getColor());
        assertEquals("square", shape.getShape());
        assertNull(shape.getId());
    }

    @Test
    void testTwoArgConstructorWithNullColor() {
        ColoredShape shape = new ColoredShape(null, "triangle");
        assertEquals("green", shape.getColor());
        assertEquals("triangle", shape.getShape());
    }

    @Test
    void testTwoArgConstructorWithNullShape() {
        ColoredShape shape = new ColoredShape("blue", null);
        assertEquals("blue", shape.getColor());
        assertEquals("circle", shape.getShape());
    }

    @Test
    void testTwoArgConstructorWithBothNull() {
        ColoredShape shape = new ColoredShape(null, null);
        assertEquals("green", shape.getColor());
        assertEquals("circle", shape.getShape());
    }

    @Test
    void testThreeArgConstructorWithAllValues() {
        ColoredShape shape = new ColoredShape(42L, "yellow", "hexagon");
        assertEquals(42L, shape.getId());
        assertEquals("yellow", shape.getColor());
        assertEquals("hexagon", shape.getShape());
    }

    @Test
    void testThreeArgConstructorWithNullValues() {
        ColoredShape shape = new ColoredShape(null, null, null);
        assertNull(shape.getId());
        assertNull(shape.getColor());
        assertNull(shape.getShape());
    }

    @Test
    void testThreeArgConstructorDoesNotApplyDefaults() {
        ColoredShape shape = new ColoredShape(1L, null, null);
        assertNull(shape.getColor());
        assertNull(shape.getShape());
    }

    @Test
    void testSetAndGetId() {
        ColoredShape shape = new ColoredShape();
        shape.setId(100L);
        assertEquals(100L, shape.getId());
    }

    @Test
    void testSetIdToNull() {
        ColoredShape shape = new ColoredShape(10L, "red", "square");
        shape.setId(null);
        assertNull(shape.getId());
    }

    @Test
    void testSetAndGetColor() {
        ColoredShape shape = new ColoredShape();
        shape.setColor("purple");
        assertEquals("purple", shape.getColor());
    }

    @Test
    void testSetColorToNull() {
        ColoredShape shape = new ColoredShape();
        shape.setColor(null);
        assertNull(shape.getColor());
    }

    @Test
    void testSetColorOverridesDefault() {
        ColoredShape shape = new ColoredShape();
        assertEquals("green", shape.getColor());
        shape.setColor("orange");
        assertEquals("orange", shape.getColor());
    }

    @Test
    void testSetAndGetShape() {
        ColoredShape shape = new ColoredShape();
        shape.setShape("rectangle");
        assertEquals("rectangle", shape.getShape());
    }

    @Test
    void testSetShapeToNull() {
        ColoredShape shape = new ColoredShape();
        shape.setShape(null);
        assertNull(shape.getShape());
    }

    @Test
    void testSetShapeOverridesDefault() {
        ColoredShape shape = new ColoredShape();
        assertEquals("circle", shape.getShape());
        shape.setShape("oval");
        assertEquals("oval", shape.getShape());
    }

    @Test
    void testToStringWithAllValues() {
        ColoredShape shape = new ColoredShape(1L, "red", "square");
        String result = shape.toString();
        assertEquals("ID: [1]: Color: [red], Shape: [square]", result);
    }

    @Test
    void testToStringWithNullId() {
        ColoredShape shape = new ColoredShape("blue", "triangle");
        String result = shape.toString();
        assertEquals("ID: [null]: Color: [blue], Shape: [triangle]", result);
    }

    @Test
    void testToStringWithDefaultValues() {
        ColoredShape shape = new ColoredShape();
        String result = shape.toString();
        assertEquals("ID: [null]: Color: [green], Shape: [circle]", result);
    }

    @Test
    void testToStringWithNullColorAndShape() {
        ColoredShape shape = new ColoredShape(5L, null, null);
        String result = shape.toString();
        assertEquals("ID: [5]: Color: [null], Shape: [null]", result);
    }

    @Test
    void testToStringAfterSetters() {
        ColoredShape shape = new ColoredShape();
        shape.setId(99L);
        shape.setColor("pink");
        shape.setShape("star");
        String result = shape.toString();
        assertEquals("ID: [99]: Color: [pink], Shape: [star]", result);
    }

    @Test
    void testMultipleSetterCallsRetainLastValue() {
        ColoredShape shape = new ColoredShape();
        shape.setColor("red");
        shape.setColor("blue");
        shape.setColor("green");
        assertEquals("green", shape.getColor());
    }

    @Test
    void testIdBoundaryValueZero() {
        ColoredShape shape = new ColoredShape(0L, "red", "square");
        assertEquals(0L, shape.getId());
    }

    @Test
    void testIdBoundaryValueNegative()