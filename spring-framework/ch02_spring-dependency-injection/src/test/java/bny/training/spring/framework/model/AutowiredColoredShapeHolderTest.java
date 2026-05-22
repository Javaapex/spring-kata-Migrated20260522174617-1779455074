package bny.training.spring.framework.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AutowiredColoredShapeHolderTest {

    @Mock
    private OrangeOval mockOrangeOval;

    private AutowiredColoredShapeHolder holder;

    @BeforeEach
    void setUp() {
        holder = new AutowiredColoredShapeHolder(mockOrangeOval);
    }

    // ---- Constructor Tests ----

    @Test
    void testNoArgConstructor_defaultQuantityIsOne() {
        AutowiredColoredShapeHolder defaultHolder = new AutowiredColoredShapeHolder();
        assertEquals(1, defaultHolder.getQuantity());
    }

    @Test
    void testNoArgConstructor_coloredShapeIsNull() {
        AutowiredColoredShapeHolder defaultHolder = new AutowiredColoredShapeHolder();
        assertNull(defaultHolder.getColoredShape());
    }

    @Test
    void testOneArgConstructor_setsOrangeOval() {
        assertSame(mockOrangeOval, holder.getColoredShape());
    }

    @Test
    void testOneArgConstructor_defaultQuantityIsOne() {
        assertEquals(1, holder.getQuantity());
    }

    @Test
    void testTwoArgConstructor_setsOrangeOvalAndQuantity() {
        AutowiredColoredShapeHolder twoArgHolder = new AutowiredColoredShapeHolder(mockOrangeOval, 5);
        assertSame(mockOrangeOval, twoArgHolder.getColoredShape());
        assertEquals(5, twoArgHolder.getQuantity());
    }

    @Test
    void testTwoArgConstructor_withZeroQuantity() {
        AutowiredColoredShapeHolder twoArgHolder = new AutowiredColoredShapeHolder(mockOrangeOval, 0);
        assertEquals(0, twoArgHolder.getQuantity());
    }

    @Test
    void testTwoArgConstructor_withNullOrangeOval() {
        AutowiredColoredShapeHolder twoArgHolder = new AutowiredColoredShapeHolder(null, 3);
        assertNull(twoArgHolder.getColoredShape());
        assertEquals(3, twoArgHolder.getQuantity());
    }

    // ---- getColoredShape / setColoredShape Tests ----

    @Test
    void testGetColoredShape_returnsSetValue() {
        OrangeOval anotherOval = mock(OrangeOval.class);
        holder.setColoredShape(anotherOval);
        assertSame(anotherOval, holder.getColoredShape());
    }

    @Test
    void testSetColoredShape_toNull() {
        holder.setColoredShape(null);
        assertNull(holder.getColoredShape());
    }

    @Test
    void testSetColoredShape_replacesExistingValue() {
        OrangeOval firstOval = mock(OrangeOval.class);
        OrangeOval secondOval = mock(OrangeOval.class);
        holder.setColoredShape(firstOval);
        holder.setColoredShape(secondOval);
        assertSame(secondOval, holder.getColoredShape());
        assertNotSame(firstOval, holder.getColoredShape());
    }

    // ---- getQuantity / setQuantity Tests ----

    @Test
    void testGetQuantity_defaultIsOne() {
        assertEquals(1, holder.getQuantity());
    }

    @Test
    void testSetQuantity_updatesValue() {
        holder.setQuantity(10);
        assertEquals(10, holder.getQuantity());
    }

    @Test
    void testSetQuantity_toZero() {
        holder.setQuantity(0);
        assertEquals(0, holder.getQuantity());
    }

    @Test
    void testSetQuantity_toNegativeValue() {
        holder.setQuantity(-5);
        assertEquals(-5, holder.getQuantity());
    }

    @Test
    void testSetQuantity_toBoundaryMaxInt() {
        holder.setQuantity(Integer.MAX_VALUE);
        assertEquals(Integer.MAX_VALUE, holder.getQuantity());
    }

    @Test
    void testSetQuantity_toBoundaryMinInt() {
        holder.setQuantity(Integer.MIN_VALUE);
        assertEquals(Integer.MIN_VALUE, holder.getQuantity());
    }

    // ---- toString Tests ----

    @Test
    void testToString_containsQuantity() {
        holder.setQuantity(3);
        String result = holder.toString();
        assertTrue(result.contains("3"), "toString should contain the quantity value");
    }

    @Test
    void testToString_containsColoredShapeRepresentation() {
        when(mockOrangeOval.toString()).thenReturn("OrangeOvalMock");
        String result = holder.toString();
        assertTrue(result.contains("OrangeOvalMock"), "toString should contain the orangeOval toString value");
    }

    @Test
    void testToString_formatMatchesExpected() {
        holder.setQuantity(2);
        when(mockOrangeOval.toString()).thenReturn("MockOval");
        String result = holder.toString();
        assertEquals("2 count of colored shape: [ MockOval ]", result);
    }

    @Test
    void testToString_withNullOrangeOval() {
        AutowiredColoredShapeHolder nullOvalHolder = new AutowiredColoredShapeHolder(