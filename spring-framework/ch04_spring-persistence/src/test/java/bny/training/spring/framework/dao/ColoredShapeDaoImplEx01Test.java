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
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ColoredShapeDaoImplEx01Test {

    @Mock
    private DataSource dataSource;

    @Mock
    private JdbcTemplate jdbcTemplate;

    private ColoredShapeDaoImplEx01 dao;

    @BeforeEach
    void setUp() throws Exception {
        dao = new ColoredShapeDaoImplEx01(dataSource);
        // Inject mocked JdbcTemplate via reflection to avoid real DB calls
        Field jdbcTemplateField = ColoredShapeDaoImplEx01.class.getDeclaredField("jdbcTemplate");
        jdbcTemplateField.setAccessible(true);
        jdbcTemplateField.set(dao, jdbcTemplate);
    }

    // ===================== create() tests =====================

    @Test
    void testCreate_callsJdbcTemplateUpdateWithCorrectSql() {
        dao.create(1, "red", "circle");

        ArgumentCaptor<String> sqlCaptor = ArgumentCaptor.forClass(String.class);
        verify(jdbcTemplate, times(1)).update(sqlCaptor.capture(), eq(1), eq("red"), eq("circle"));

        String capturedSql = sqlCaptor.getValue();
        assertTrue(capturedSql.contains("insert into coloredshape"));
        assertTrue(capturedSql.contains("id, color, shape"));
    }

    @Test
    void testCreate_withDifferentValues_passesCorrectParameters() {
        dao.create(42, "blue", "square");

        verify(jdbcTemplate).update(
                eq("insert into coloredshape (id, color, shape) values (?, ?, ?)"),
                eq(42),
                eq("blue"),
                eq("square")
        );
    }

    @Test
    void testCreate_withNullColorAndShape_passesNullsToJdbc() {
        dao.create(99, null, null);

        verify(jdbcTemplate).update(
                eq("insert into coloredshape (id, color, shape) values (?, ?, ?)"),
                eq(99),
                isNull(),
                isNull()
        );
    }

    @Test
    void testCreate_whenJdbcThrowsException_propagatesException() {
        doThrow(new RuntimeException("DB error")).when(jdbcTemplate)
                .update(anyString(), anyInt(), any(), any());

        assertThrows(RuntimeException.class, () -> dao.create(1, "red", "circle"));
    }

    // ===================== getColoredShape() tests =====================

    @Test
    void testGetColoredShape_returnsColoredShapeFromJdbc() {
        ColoredShape expected = new ColoredShape();
        expected.setId(1L);
        expected.setColor("green");
        expected.setShape("triangle");

        when(jdbcTemplate.queryForObject(anyString(), any(Object[].class), any(RowMapper.class)))
                .thenReturn(expected);

        ColoredShape result = dao.getColoredShape(1);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("green", result.getColor());
        assertEquals("triangle", result.getShape());
    }

    @Test
    void testGetColoredShape_callsJdbcWithCorrectIdAndSql() {
        ColoredShape expected = new ColoredShape();
        expected.setId(5L);
        expected.setColor("yellow");
        expected.setShape("pentagon");

        when(jdbcTemplate.queryForObject(anyString(), any(Object[].class), any(RowMapper.class)))
                .thenReturn(expected);

        dao.getColoredShape(5);

        ArgumentCaptor<Object[]> argsCaptor = ArgumentCaptor.forClass(Object[].class);
        ArgumentCaptor<String> sqlCaptor = ArgumentCaptor.forClass(String.class);

        verify(jdbcTemplate).queryForObject(sqlCaptor.capture(), argsCaptor.capture(), any(RowMapper.class));

        assertEquals("select * from coloredshape where id = ?", sqlCaptor.getValue());
        assertEquals(1, argsCaptor.getValue().length);
        assertEquals(5, argsCaptor.getValue()[0]);
    }

    @Test
    void testGetColoredShape_whenJdbcReturnsNull_returnsNull() {
        when(jdbcTemplate.queryForObject(anyString(), any(Object[].class), any(RowMapper.class)))
                .thenReturn(null);

        ColoredShape result = dao.getColoredShape(999);

        assertNull(result);
    }

    @Test
    void testGetColoredShape_whenJdbcThrowsException_propagatesException() {
        when(jdbcTemplate.queryForObject(anyString(), any(Object[].class), any(RowMapper.class)))
                .thenThrow(new RuntimeException("Not found"));

        assertThrows(RuntimeException.class, () -> dao.getColoredShape(1));
    }

    // ===================== listColoredShapes() tests =====================

    @Test
    void testListColoredShapes_returnsListFromJdbc