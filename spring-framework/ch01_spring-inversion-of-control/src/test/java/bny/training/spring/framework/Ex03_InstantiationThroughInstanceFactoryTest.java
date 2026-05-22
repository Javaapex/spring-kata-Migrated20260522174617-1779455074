package bny.training.spring.framework;

import bny.training.spring.framework.model.ColoredShape;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Ex03_InstantiationThroughInstanceFactoryTest {

    private Ex03_InstantiationThroughInstanceFactory factory;

    @BeforeEach
    void setUp() {
        factory = new Ex03_InstantiationThroughInstanceFactory();
    }

    @Test
    void testGetInstance_returnsNonNullColoredShape() {
        ColoredShape result = factory.getInstance();
        assertNotNull(result, "getInstance() should return a non-null ColoredShape");
    }

    @Test
    void testGetInstance_returnsColoredShapeWithRedColor() {
        ColoredShape result = factory.getInstance();
        assertNotNull(result);
        assertEquals("red", result.getColor(), "Expected color to be 'red'");
    }

    @Test
    void testGetInstance_returnsColoredShapeWithRhombusShape() {
        ColoredShape result = factory.getInstance();
        assertNotNull(result);
        assertEquals("rhombus", result.getShape(), "Expected shape to be 'rhombus'");
    }

    @Test
    void testGetInstance_returnsCorrectColorAndShape() {
        ColoredShape result = factory.getInstance();
        assertNotNull(result);
        assertEquals("red", result.getColor());
        assertEquals("rhombus", result.getShape());
    }

    @Test
    void testGetInstance_calledMultipleTimes_returnsNewInstanceEachTime() {
        ColoredShape first = factory.getInstance();
        ColoredShape second = factory.getInstance();
        assertNotNull(first);
        assertNotNull(second);
        assertNotSame(first, second, "Each call to getInstance() should return a new object");
    }

    @Test
    void testGetInstance_calledMultipleTimes_eachHasCorrectValues() {
        ColoredShape first = factory.getInstance();
        ColoredShape second = factory.getInstance();
        assertEquals("red", first.getColor());
        assertEquals("rhombus", first.getShape());
        assertEquals("red", second.getColor());
        assertEquals("rhombus", second.getShape());
    }

    @Test
    void testConstructor_instantiationSucceeds() {
        Ex03_InstantiationThroughInstanceFactory instance =
                new Ex03_InstantiationThroughInstanceFactory();
        assertNotNull(instance, "Constructor should successfully create an instance");
    }

    @Test
    void testGetInstance_returnTypeIsColoredShape() {
        ColoredShape result = factory.getInstance();
        assertInstanceOf(ColoredShape.class, result,
                "getInstance() should return an instance of ColoredShape");
    }

    @Test
    void testGetInstance_colorIsNotNull() {
        ColoredShape result = factory.getInstance();
        assertNotNull(result.getColor(), "Color should not be null");
    }

    @Test
    void testGetInstance_shapeIsNotNull() {
        ColoredShape result = factory.getInstance();
        assertNotNull(result.getShape(), "Shape should not be null");
    }

    @Test
    void testGetInstance_colorIsNotEmpty() {
        ColoredShape result = factory.getInstance();
        assertFalse(result.getColor().isEmpty(), "Color should not be empty");
    }

    @Test
    void testGetInstance_shapeIsNotEmpty() {
        ColoredShape result = factory.getInstance();
        assertFalse(result.getShape().isEmpty(), "Shape should not be empty");
    }

    @Test
    void testGetInstance_differentFactoryInstances_returnEquivalentResults() {
        Ex03_InstantiationThroughInstanceFactory factory2 =
                new Ex03_InstantiationThroughInstanceFactory();
        ColoredShape result1 = factory.getInstance();
        ColoredShape result2 = factory2.getInstance();
        assertEquals(result1.getColor(), result2.getColor(),
                "Both factories should produce ColoredShape with same color");
        assertEquals(result1.getShape(), result2.getShape(),
                "Both factories should produce ColoredShape with same shape");
    }
}