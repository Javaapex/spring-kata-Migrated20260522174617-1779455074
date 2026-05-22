package bny.training.spring.framework.dao;

import bny.training.spring.framework.model.ColoredShape;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import jakarta.sql.DataSource;
import java.lang.reflect.Field;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ColoredShapeDaoImplEx02Test {

    @Mock
    private DataSource dataSource;

    @Mock
    private JdbcTemplate jdbcTemplate;

    private ColoredShapeDaoImplEx02 dao;

    @BeforeEach
    void setUp() throws Exception {
        dao = new ColoredShapeDaoImplEx02(dataSource);
        Field jdbcTemplateField = ColoredShapeDaoImplEx02.class.getDeclaredField("jdbcTemplate");
        jdbcTemplateField.setAccessible(true);
        jdbcTemplateField.set(dao, jdbcTemplate);
    }

    // ---- create() tests ----

    @Test
    void testCreate_executesInsertWithCorrectParameters() {
        String expectedSql = "insert into coloredshape (id, color, shape) values (?, ?, ?)";
        when(jdbcTemplate.update(eq(expectedSql), eq(1), eq("red"), eq("circle"))).thenReturn(1);

        dao.create(1, "red", "circle");

        verify(jdbcTemplate, times(1)).update(eq(expectedSql), eq(1), eq("red"), eq("circle"));
    }

    @Test
    void testCreate_withDifferentValues_executesInsert() {
        String expectedSql = "insert into coloredshape (id, color, shape) values (?, ?, ?)";
        when(jdbcTemplate.update(eq(expectedSql), eq(99), eq("blue"), eq("square"))).thenReturn(1);

        dao.create(99, "blue", "square");

        verify(jdbcTemplate, times(1)).update(eq(expectedSql), eq(99), eq("blue"), eq("square"));
    }

    @Test
    void testCreate_withNullColorAndShape_executesInsert() {
        String expectedSql = "insert into coloredshape (id, color, shape) values (?, ?, ?)";
        when(jdbcTemplate.update(eq(expectedSql), eq(5), isNull(), isNull())).thenReturn(1);

        dao.create(5, null, null);

        verify(jdbcTemplate, times(1)).update(eq(expectedSql), eq(5), isNull(), isNull());
    }

    @Test
    void testCreate_jdbcTemplateThrowsException_propagatesException() {
        String expectedSql = "insert into coloredshape (id, color, shape) values (?, ?, ?)";
        when(jdbcTemplate.update(eq(expectedSql), anyInt(), anyString(), anyString()))
                .thenThrow(new RuntimeException("DB error"));

        assertThrows(RuntimeException.class, () -> dao.create(1, "red", "circle"));
    }

    // ---- getColoredShape() tests ----

    @Test
    void testGetColoredShape_returnsCorrectShape() {
        String expectedSql = "select * from coloredshape where id = ?";
        ColoredShape expected = new ColoredShape();
        expected.setId(1L);
        expected.setColor("red");
        expected.setShape("circle");

        when(jdbcTemplate.queryForObject(eq(expectedSql), any(Object[].class), any(RowMapper.class)))
                .thenReturn(expected);

        ColoredShape result = dao.getColoredShape(1);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("red", result.getColor());
        assertEquals("circle", result.getShape());
    }

    @Test
    void testGetColoredShape_withDifferentId_returnsCorrectShape() {
        String expectedSql = "select * from coloredshape where id = ?";
        ColoredShape expected = new ColoredShape();
        expected.setId(42L);
        expected.setColor("green");
        expected.setShape("triangle");

        when(jdbcTemplate.queryForObject(eq(expectedSql), any(Object[].class), any(RowMapper.class)))
                .thenReturn(expected);

        ColoredShape result = dao.getColoredShape(42);

        assertNotNull(result);
        assertEquals(42L, result.getId());
        assertEquals("green", result.getColor());
        assertEquals("triangle", result.getShape());
    }

    @Test
    void testGetColoredShape_whenNotFound_throwsException() {
        String expectedSql = "select * from coloredshape where id = ?";
        when(jdbcTemplate.queryForObject(eq(expectedSql), any(Object[].class), any(RowMapper.class)))
                .thenThrow(new RuntimeException("No result found"));

        assertThrows(RuntimeException.class, () -> dao.getColoredShape(999));
    }

    @Test
    void testGetColoredShape_passesCorrectIdInObjectArray() {
        String expectedSql = "select * from coloredshape where id = ?";
        ColoredShape expected = new ColoredShape();
        expected.setId(7L);