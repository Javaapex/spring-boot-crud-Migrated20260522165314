package com.jsp.SpringBootCRUD;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StudentTest {

    private Student student;

    @BeforeEach
    void setUp() {
        student = new Student();
    }

    // Tests for getId() and setId()

    @Test
    void testSetIdAndGetId_positiveValue() {
        student.setId(42);
        assertEquals(42, student.getId());
    }

    @Test
    void testSetIdAndGetId_zeroValue() {
        student.setId(0);
        assertEquals(0, student.getId());
    }

    @Test
    void testSetIdAndGetId_negativeValue() {
        student.setId(-1);
        assertEquals(-1, student.getId());
    }

    @Test
    void testSetIdAndGetId_maxIntValue() {
        student.setId(Integer.MAX_VALUE);
        assertEquals(Integer.MAX_VALUE, student.getId());
    }

    @Test
    void testSetIdAndGetId_minIntValue() {
        student.setId(Integer.MIN_VALUE);
        assertEquals(Integer.MIN_VALUE, student.getId());
    }

    // Tests for getName() and setName()

    @Test
    void testSetNameAndGetName_normalName() {
        student.setName("Alice");
        assertEquals("Alice", student.getName());
    }

    @Test
    void testSetNameAndGetName_nullName() {
        student.setName(null);
        assertNull(student.getName());
    }

    @Test
    void testSetNameAndGetName_emptyString() {
        student.setName("");
        assertEquals("", student.getName());
    }

    @Test
    void testSetNameAndGetName_nameWithSpaces() {
        student.setName("John Doe");
        assertEquals("John Doe", student.getName());
    }

    @Test
    void testSetNameAndGetName_nameWithSpecialCharacters() {
        student.setName("O'Brien-Smith");
        assertEquals("O'Brien-Smith", student.getName());
    }

    @Test
    void testSetNameAndGetName_longName() {
        String longName = "A".repeat(255);
        student.setName(longName);
        assertEquals(longName, student.getName());
    }

    // Tests for getEmail() and setEmail()

    @Test
    void testSetEmailAndGetEmail_validEmail() {
        student.setEmail("alice@example.com");
        assertEquals("alice@example.com", student.getEmail());
    }

    @Test
    void testSetEmailAndGetEmail_nullEmail() {
        student.setEmail(null);
        assertNull(student.getEmail());
    }

    @Test
    void testSetEmailAndGetEmail_emptyEmail() {
        student.setEmail("");
        assertEquals("", student.getEmail());
    }

    @Test
    void testSetEmailAndGetEmail_emailWithSubdomain() {
        student.setEmail("user@mail.example.co.uk");
        assertEquals("user@mail.example.co.uk", student.getEmail());
    }

    @Test
    void testSetEmailAndGetEmail_emailWithPlusSign() {
        student.setEmail("user+tag@example.com");
        assertEquals("user+tag@example.com", student.getEmail());
    }

    // Tests for default state

    @Test
    void testDefaultId_isZero() {
        assertEquals(0, student.getId());
    }

    @Test
    void testDefaultName_isNull() {
        assertNull(student.getName());
    }

    @Test
    void testDefaultEmail_isNull() {
        assertNull(student.getEmail());
    }

    // Tests for independent field mutation

    @Test
    void testFieldsAreIndependent_settingNameDoesNotAffectEmail() {
        student.setEmail("original@example.com");
        student.setName("Bob");
        assertEquals("original@example.com", student.getEmail());
        assertEquals("Bob", student.getName());
    }

    @Test
    void testFieldsAreIndependent_settingIdDoesNotAffectName() {
        student.setName("Carol");
        student.setId(99);
        assertEquals("Carol", student.getName());
        assertEquals(99, student.getId());
    }

    @Test
    void testFieldsAreIndependent_settingEmailDoesNotAffectId() {
        student.setId(7);
        student.setEmail("test@test.com");
        assertEquals(7, student.getId());
        assertEquals("test@test.com", student.getEmail());
    }

    // Tests for overwriting values

    @Test
    void testSetId_overwriteExistingValue() {
        student.setId(10);
        student.setId(20);
        assertEquals(20, student.getId());
    }

    @Test
    void testSetName_overwriteExistingValue() {
        student.setName("First");
        student.setName("Second");
        assertEquals("Second", student.getName());
    }

    @Test
    void testSetEmail_overwriteExistingValue() {
        student.setEmail("first@example.com");
        student.setEmail("second@example.com");
        assertEquals("second@example.com", student.getEmail());
    }

    // Tests for full object population

    @Test
    void testFullStudentPopulation() {
        student.setId(1);
        student.setName("Diana");
        student.setEmail("diana@example.com");

        assertEquals(1, student.getId());
        assertEquals("Diana", student.getName());
        assertEquals("diana@example.com", student.getEmail());
    }

    @Test
    void testMultipleStudentsAreIndependent() {
        Student student1 = new Student();
        Student student2 = new Student();

        student1.setId(1);
        student1