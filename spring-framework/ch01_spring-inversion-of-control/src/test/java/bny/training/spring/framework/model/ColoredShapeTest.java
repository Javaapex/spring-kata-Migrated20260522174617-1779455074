package bny.training.spring.framework.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ColoredShapeTest {

    @Test
    void testNoArgConstructorDefaultColor() {
        ColoredShape shape = new ColoredShape();
        assertEquals("green", shape.getColor());
    }

    @Test
    void testNoArgConstructorDefaultType() {
        ColoredShape shape = new ColoredShape();
        assertEquals("circle", shape.getType());
    }

    @Test
    void testParameterizedConstructorSetsColorAndType() {
        ColoredShape shape = new ColoredShape("red", "square");
        assertEquals("red", shape.getColor());
        assertEquals("square", shape.getType());
    }

    @Test
    void testParameterizedConstructorWithNullColorKeepsDefault() {
        ColoredShape shape = new ColoredShape(null, "triangle");
        assertEquals("green", shape.getColor());
        assertEquals("triangle", shape.getType());
    }

    @Test
    void testParameterizedConstructorWithNullTypeKeepsDefault() {
        ColoredShape shape = new ColoredShape("blue", null);
        assertEquals("blue", shape.getColor());
        assertEquals("circle", shape.getType());
    }

    @Test
    void testParameterizedConstructorWithBothNullKeepsDefaults() {
        ColoredShape shape = new ColoredShape(null, null);
        assertEquals("green", shape.getColor());
        assertEquals("circle", shape.getType());
    }

    @Test
    void testSetColorUpdatesColor() {
        ColoredShape shape = new ColoredShape();
        shape.setColor("yellow");
        assertEquals("yellow", shape.getColor());
    }

    @Test
    void testSetColorWithNull() {
        ColoredShape shape = new ColoredShape("red", "square");
        shape.setColor(null);
        assertNull(shape.getColor());
    }

    @Test
    void testSetColorOverwritesPreviousValue() {
        ColoredShape shape = new ColoredShape("red", "square");
        shape.setColor("purple");
        assertEquals("purple", shape.getColor());
    }

    @Test
    void testSetTypeUpdatesType() {
        ColoredShape shape = new ColoredShape();
        shape.setType("rectangle");
        assertEquals("rectangle", shape.getType());
    }

    @Test
    void testSetTypeWithNull() {
        ColoredShape shape = new ColoredShape("red", "square");
        shape.setType(null);
        assertNull(shape.getType());
    }

    @Test
    void testSetTypeOverwritesPreviousValue() {
        ColoredShape shape = new ColoredShape("red", "square");
        shape.setType("hexagon");
        assertEquals("hexagon", shape.getType());
    }

    @Test
    void testToStringWithDefaultValues() {
        ColoredShape shape = new ColoredShape();
        assertEquals("green circle", shape.toString());
    }

    @Test
    void testToStringWithParameterizedConstructor() {
        ColoredShape shape = new ColoredShape("blue", "triangle");
        assertEquals("blue triangle", shape.toString());
    }

    @Test
    void testToStringAfterSetters() {
        ColoredShape shape = new ColoredShape();
        shape.setColor("orange");
        shape.setType("oval");
        assertEquals("orange oval", shape.toString());
    }

    @Test
    void testToStringFormatContainsSpace() {
        ColoredShape shape = new ColoredShape("red", "square");
        String result = shape.toString();
        assertTrue(result.contains(" "));
        assertEquals("red square", result);
    }

    @Test
    void testToStringWithNullColorAfterSetter() {
        ColoredShape shape = new ColoredShape("red", "square");
        shape.setColor(null);
        String result = shape.toString();
        assertEquals("null square", result);
    }

    @Test
    void testToStringWithNullTypeAfterSetter() {
        ColoredShape shape = new ColoredShape("red", "square");
        shape.setType(null);
        String result = shape.toString();
        assertEquals("red null", result);
    }

    @Test
    void testGetColorAfterMultipleSetCalls() {
        ColoredShape shape = new ColoredShape();
        shape.setColor("red");
        shape.setColor("blue");
        shape.setColor("green");
        assertEquals("green", shape.getColor());
    }

    @Test
    void testGetTypeAfterMultipleSetCalls() {
        ColoredShape shape = new ColoredShape();
        shape.setType("square");
        shape.setType("triangle");
        shape.setType("circle");
        assertEquals("circle", shape.getType());
    }

    @Test
    void testTwoInstancesAreIndependent() {
        ColoredShape shape1 = new ColoredShape("red", "square");
        ColoredShape shape2 = new ColoredShape("blue", "circle");
        assertEquals("red", shape1.getColor());
        assertEquals("blue", shape2.getColor());
        assertEquals("square", shape1.getType());
        assertEquals("circle", shape2.getType());
    }

    @Test
    void testEmptyStringColorAndType() {
        ColoredShape shape = new ColoredShape("", "");
        assertEquals("", shape.getColor());
        assertEquals("", shape.getType());
        assertEquals(" ", shape.toString());
    }
}