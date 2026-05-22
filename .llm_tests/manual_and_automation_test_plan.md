# Test Plan: Migrated Spring Boot CRUD Application (Java 17)

---

## 1. Unit Test Inventory

### 1.1 `ResponseStructure<T>`

| Method | Assertions |
|---|---|
| `setStatusCode(int)` / `getStatusCode()` | Returns exact int set; default is `0` |
| `setMessage(String)` / `getMessage()` | Returns exact String set; accepts `null` |
| `setData(T)` / `getData()` | Returns correct typed object; supports `null`; works with `Student`, `List<Student>`, `String` |
| Generic type safety | Compile-time: no unchecked cast warnings with `Student` type param |

```java
// Example: ResponseStructureTest.java
@Test
void testResponseStructureWithStudentType() {
    ResponseStructure<Student> rs = new ResponseStructure<>();
    Student s = new Student();
    s.setId(1);
    s.setName("Alice");
    s.setEmail("alice@test.com");

    rs.setStatusCode(200);
    rs.setMessage("Success");
    rs.setData(s);

    assertEquals(200, rs.getStatusCode());
    assertEquals("Success", rs.getMessage());
    assertEquals("Alice", rs.getData().getName());
}

@Test
void testNullDataAllowed() {
    ResponseStructure<Student> rs = new ResponseStructure<>();
    rs.setData(null);
    assertNull(rs.getData());
}

@Test
void testNullMessageAllowed() {
    ResponseStructure<String> rs = new ResponseStructure<>();
    rs.setMessage(null);
    assertNull(rs.getMessage());
}
```

---

### 1.2 `Student`

| Method | Assertions |
|---|---|
| `setId(int)` / `getId()` | Returns exact int; `0` by default |
| `setName(String)` / `getName()` | Returns exact String; accepts `null` |
| `setEmail(String)` / `getEmail()` | Returns exact String; accepts `null` |
| JPA `@Entity` presence | Class is annotated; `@Id` field exists |
| `@GeneratedValue` strategy | Strategy is `IDENTITY` |

```java
// Example: StudentTest.java
@Test
void testStudentGettersAndSetters() {
    Student student = new Student();
    student.setId(42);
    student.setName("Bob");
    student.setEmail("bob@example.com");

    assertEquals(42, student.getId());
    assertEquals("Bob", student.getName());
    assertEquals("bob@example.com", student.getEmail());
}

@Test
void testStudentDefaultValues() {
    Student student = new Student();
    assertEquals(0, student.getId());
    assertNull(student.getName());
    assertNull(student.getEmail());
}

@Test
void testEntityAnnotationPresent() {
    assertTrue(Student.class.isAnnotationPresent(jakarta.persistence.Entity.class));
}
```

---

### 1.3 `SpringBootCrudApplication`

| Method | Assertions |
|---|---|
| `main(String[])` | Application context loads without exceptions |
| `@SpringBootApplication` | Annotation is present on class |

```java
// Example: SpringBootCrudApplicationTest.java
@SpringBootTest
class SpringBootCrudApplicationTest {

    @Test
    void contextLoads() {
        // Passes if no exception is thrown
    }
}
```

---

## 2. Automated Test Plan

### 2.1 Integration Tests

> **Tooling:** JUnit 5, Spring Boot Test, H2 in-memory DB, MockMvc

#### Student Repository Integration

```java
@DataJpaTest
class StudentRepositoryIntegrationTest {

    @Autowired
    private StudentRepository studentRepository; // assumed to exist

    @Test
    void testSaveAndFindStudent() {
        Student s = new Student();
        s.setName("Carol");
        s.setEmail("carol@test.com");
        Student saved = studentRepository.save(s);

        assertNotNull(saved.getId());
        assertEquals("Carol", saved.getName());
    }

    @Test
    void testDeleteStudent() {
        Student s = new Student();
        s.setName("Dave");
        s.setEmail("dave@test.com");
        Student saved = studentRepository.save(s);
        studentRepository.deleteById(saved.getId());

        assertFalse(studentRepository.findById(saved.getId()).isPresent());
    }
}
```

#### Application Context Integration

| Test ID | Description | Expected Result |
|---|---|---|
| INT-01 | Spring context loads with all beans | No `BeanCreationException` |
| INT-02 | H2 datasource auto-configured | `Student` table created on startup |
| INT-03 | JPA entity mapping valid | No `SchemaValidationException` |

---

### 2.2 API / REST Endpoint Tests (MockMvc)

> Assumes standard REST controller exists for `Student`

| Test ID | Endpoint | Method | Input | Expected Status | Expected Body |
|---|---|---|---|---|---|
| API-01 | `/students` | `POST` | Valid Student JSON | `201 Created` | `ResponseStructure` with saved student |
| API-02 | `/students/{id}` | `GET` | Valid ID | `200 OK` | `ResponseStructure` with student data |
| API-03 | `/students/{id}` | `GET` | Invalid ID | `404 Not Found` | `ResponseStructure` with error message |
| API-04 | `/students` | `GET` | — | `200 OK` | `ResponseStructure` with list |
| API-05 | `/students/{id}` | `PUT` | Updated Student JSON | `200 OK` | `ResponseStructure` with updated data |
| API-06 | `/students/{id}` | `DELETE` | Valid ID | `200 OK` | `ResponseStructure` with success message |
| API-07 | `/students` | `POST` | Missing required fields