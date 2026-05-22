# Test Plan: Migrated Java Spring Boot Todo Application

---

## 1. Unit Test Inventory

### 1.1 `TodoApplication`

| Class/Method | What to Assert |
|---|---|
| `main(String[] args)` | Spring context loads without exceptions |
| `@SpringBootApplication` scan | All beans in `bny.training.spring.boot` package are registered |

```java
@SpringBootTest
class TodoApplicationTest {
    @Test
    void contextLoads() { }

    @Test
    void mainMethodStartsApplication() {
        assertDoesNotThrow(() -> TodoApplication.main(new String[]{}));
    }
}
```

---

### 1.2 `TodoConstants`

| Constant | What to Assert |
|---|---|
| `INVALID_ID_MESSAGE` | Format string produces expected output with `String.format` |
| `INVALID_NULL_ASSIGNEE_MESSAGE` | Non-null, non-empty, contains `%s` placeholder |
| `INVALID_ASSIGNEE_LENGTH_MESSAGE` | Formatted output includes assignee value and length range |
| `TODO_NOT_FOUND_EXCEPTION` | Formatted output includes the provided ID |

```java
class TodoConstantsTest {

    @Test
    void invalidIdMessage_formatsCorrectly() {
        String result = String.format(TodoConstants.INVALID_ID_MESSAGE, "abc");
        assertEquals("Invalid id input [abc]", result);
    }

    @Test
    void invalidNullAssigneeMessage_formatsCorrectly() {
        String result = String.format(TodoConstants.INVALID_NULL_ASSIGNEE_MESSAGE, "null");
        assertTrue(result.contains("null"));
    }

    @Test
    void invalidAssigneeLengthMessage_formatsCorrectly() {
        String result = String.format(TodoConstants.INVALID_ASSIGNEE_LENGTH_MESSAGE, "ab");
        assertTrue(result.contains("ab") && result.contains("6") && result.contains("7"));
    }

    @Test
    void todoNotFoundException_formatsCorrectly() {
        String result = String.format(TodoConstants.TODO_NOT_FOUND_EXCEPTION, "42");
        assertEquals("A Todo with id [42] was not found.", result);
    }

    @Test
    void todoConstants_isNotInstantiable() {
        // Verify utility class pattern
        Constructor<?>[] ctors = TodoConstants.class.getDeclaredConstructors();
        assertEquals(1, ctors.length);
        assertFalse(ctors[0].isAccessible());
    }
}
```

---

### 1.3 `ProfileConfigurationProperties`

| Method | What to Assert |
|---|---|
| `getTitle()` | Returns `"Todo Default Service"` when no config override |
| `setTitle(String)` | Updates title field correctly |
| `getDescriptiveText()` | Returns `"default"` when no config override |
| `@ConfigurationProperties("todo")` | Binds `todo.title` and `todo.descriptiveText` from `application.properties` |
| `@Component` | Bean is present in Spring context |

```java
@SpringBootTest
class ProfileConfigurationPropertiesTest {

    @Autowired
    private ProfileConfigurationProperties props;

    @Test
    void defaultTitle_isCorrect() {
        assertEquals("Todo Default Service", props.getTitle());
    }

    @Test
    void defaultDescriptiveText_isCorrect() {
        assertEquals("default", props.getDescriptiveText());
    }

    @Test
    void setTitle_updatesValue() {
        ProfileConfigurationProperties local = new ProfileConfigurationProperties();
        local.setTitle("New Title");
        assertEquals("New Title", local.getTitle());
    }

    @Test
    void bean_isRegisteredInContext() {
        assertNotNull(props);
    }
}
```

---

## 2. Automated Test Plan

### 2.1 Integration Tests

| Test ID | Scenario | Endpoint (Assumed) | Assertion |
|---|---|---|---|
| INT-01 | Application starts and health endpoint responds | `GET /actuator/health` | HTTP 200, `{"status":"UP"}` |
| INT-02 | Fetch all todos | `GET /todos` | HTTP 200, returns JSON array |
| INT-03 | Fetch todo by valid ID | `GET /todos/{id}` | HTTP 200, correct todo body |
| INT-04 | Fetch todo by invalid ID | `GET /todos/abc` | HTTP 400, contains `INVALID_ID_MESSAGE` |
| INT-05 | Fetch todo by non-existent ID | `GET /todos/9999` | HTTP 404, contains `TODO_NOT_FOUND_EXCEPTION` |
| INT-06 | Create todo with valid payload | `POST /todos` | HTTP 201, returns created todo with ID |
| INT-07 | Create todo with invalid assignee (null) | `POST /todos` | HTTP 400, contains `INVALID_NULL_ASSIGNEE_MESSAGE` |
| INT-08 | Create todo with assignee length violation | `POST /todos` | HTTP 400, contains `INVALID_ASSIGNEE_LENGTH_MESSAGE` |
| INT-09 | Update existing todo | `PUT /todos/{id}` | HTTP 200, updated fields reflected |
| INT-10 | Delete existing todo | `DELETE /todos/{id}` | HTTP 204, subsequent GET returns 404 |
| INT-11 | Profile config properties loaded | `GET /actuator/env` | `todo.title` and `todo.descriptiveText` present |

```java
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class TodoIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void healthEndpoint_returnsUp() {
        ResponseEntity<String> response = restTemplate.getForEntity("/actuator/health", String.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().contains("UP"));
    }

    @Test
    void getTodos