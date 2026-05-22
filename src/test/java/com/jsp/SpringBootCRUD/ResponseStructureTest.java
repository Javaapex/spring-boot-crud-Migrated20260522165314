package com.jsp.SpringBootCRUD;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ResponseStructureTest {

    private ResponseStructure<String> stringResponse;
    private ResponseStructure<Integer> intResponse;
    private ResponseStructure<Object> objectResponse;

    @BeforeEach
    void setUp() {
        stringResponse = new ResponseStructure<>();
        intResponse = new ResponseStructure<>();
        objectResponse = new ResponseStructure<>();
    }

    // ---- statusCode tests ----

    @Test
    void testSetAndGetStatusCode_positiveValue() {
        stringResponse.setStatusCode(200);
        assertEquals(200, stringResponse.getStatusCode());
    }

    @Test
    void testSetAndGetStatusCode_zeroValue() {
        stringResponse.setStatusCode(0);
        assertEquals(0, stringResponse.getStatusCode());
    }

    @Test
    void testSetAndGetStatusCode_negativeValue() {
        stringResponse.setStatusCode(-1);
        assertEquals(-1, stringResponse.getStatusCode());
    }

    @Test
    void testSetAndGetStatusCode_errorCode() {
        stringResponse.setStatusCode(500);
        assertEquals(500, stringResponse.getStatusCode());
    }

    @Test
    void testSetAndGetStatusCode_overwriteValue() {
        stringResponse.setStatusCode(200);
        stringResponse.setStatusCode(404);
        assertEquals(404, stringResponse.getStatusCode());
    }

    @Test
    void testDefaultStatusCode_isZero() {
        ResponseStructure<String> fresh = new ResponseStructure<>();
        assertEquals(0, fresh.getStatusCode());
    }

    // ---- message tests ----

    @Test
    void testSetAndGetMessage_normalString() {
        stringResponse.setMessage("Success");
        assertEquals("Success", stringResponse.getMessage());
    }

    @Test
    void testSetAndGetMessage_emptyString() {
        stringResponse.setMessage("");
        assertEquals("", stringResponse.getMessage());
    }

    @Test
    void testSetAndGetMessage_nullValue() {
        stringResponse.setMessage(null);
        assertNull(stringResponse.getMessage());
    }

    @Test
    void testSetAndGetMessage_overwriteValue() {
        stringResponse.setMessage("First");
        stringResponse.setMessage("Second");
        assertEquals("Second", stringResponse.getMessage());
    }

    @Test
    void testSetAndGetMessage_specialCharacters() {
        String special = "Error: <>&\"'";
        stringResponse.setMessage(special);
        assertEquals(special, stringResponse.getMessage());
    }

    @Test
    void testDefaultMessage_isNull() {
        ResponseStructure<String> fresh = new ResponseStructure<>();
        assertNull(fresh.getMessage());
    }

    // ---- data tests (String type) ----

    @Test
    void testSetAndGetData_stringType() {
        stringResponse.setData("Hello World");
        assertEquals("Hello World", stringResponse.getData());
    }

    @Test
    void testSetAndGetData_nullData() {
        stringResponse.setData(null);
        assertNull(stringResponse.getData());
    }

    @Test
    void testSetAndGetData_emptyString() {
        stringResponse.setData("");
        assertEquals("", stringResponse.getData());
    }

    @Test
    void testSetAndGetData_overwriteData() {
        stringResponse.setData("First");
        stringResponse.setData("Second");
        assertEquals("Second", stringResponse.getData());
    }

    // ---- data tests (Integer type) ----

    @Test
    void testSetAndGetData_integerType() {
        intResponse.setData(42);
        assertEquals(42, intResponse.getData());
    }

    @Test
    void testSetAndGetData_integerZero() {
        intResponse.setData(0);
        assertEquals(0, intResponse.getData());
    }

    @Test
    void testSetAndGetData_integerNegative() {
        intResponse.setData(-100);
        assertEquals(-100, intResponse.getData());
    }

    @Test
    void testDefaultData_isNull() {
        ResponseStructure<Integer> fresh = new ResponseStructure<>();
        assertNull(fresh.getData());
    }

    // ---- data tests (List type) ----

    @Test
    void testSetAndGetData_listType() {
        ResponseStructure<List<String>> listResponse = new ResponseStructure<>();
        List<String> items = Arrays.asList("a", "b", "c");
        listResponse.setData(items);
        assertEquals(3, listResponse.getData().size());
        assertEquals("a", listResponse.getData().get(0));
        assertEquals("b", listResponse.getData().get(1));
        assertEquals("c", listResponse.getData().get(2));
    }

    @Test
    void testSetAndGetData_emptyList() {
        ResponseStructure<List<String>> listResponse = new ResponseStructure<>();
        List<String> emptyList = Arrays.asList();
        listResponse.setData(emptyList);
        assertNotNull(listResponse.getData());
        assertTrue(listResponse.getData().isEmpty());
    }

    // ---- combined field tests ----

    @Test
    void testAllFieldsSetTogether() {
        stringResponse.setStatusCode(200);
        stringResponse.setMessage("OK");
        stringResponse.setData("payload");

        assertEquals(200, stringResponse.getStatusCode());
        assertEquals("OK", stringResponse.getMessage());
        assertEquals("payload", stringResponse.getData());
    }

    @Test
    void testAllFieldsSetToErrorState() {
        stringResponse.setStatusCode(404);
        stringResponse.setMessage("Not Found");
        stringResponse.setData(null);

        assertEquals(404, stringResponse.getStatusCode());
        assertEquals("Not Found", string