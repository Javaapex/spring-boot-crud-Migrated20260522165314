package com.jsp.SpringBootCRUD;

import com.jsp.SpringBootCRUD.Dto.ResponseStructure;
import com.jsp.SpringBootCRUD.Dto.Student;
import com.jsp.SpringBootCRUD.Service.StudentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class StudentControllerTest {

    @Mock
    private StudentService studentService;

    @InjectMocks
    private StudentController studentController;

    private Student student;
    private ResponseStructure<Student> studentResponse;
    private ResponseStructure<List<Student>> studentListResponse;
    private ResponseStructure<String> stringResponse;

    @BeforeEach
    void setUp() {
        student = new Student();
        student.setId(1);
        student.setName("John Doe");
        student.setMarks(85);

        studentResponse = new ResponseStructure<>();
        studentResponse.setStatus(200);
        studentResponse.setMessage("Success");
        studentResponse.setData(student);

        studentListResponse = new ResponseStructure<>();
        studentListResponse.setStatus(200);
        studentListResponse.setMessage("Success");
        studentListResponse.setData(Arrays.asList(student));

        stringResponse = new ResponseStructure<>();
        stringResponse.setStatus(200);
        stringResponse.setMessage("Success");
        stringResponse.setData("Student deleted successfully");
    }

    // ===================== saveStudent Tests =====================

    @Test
    void testSaveStudent_ReturnsResponseStructureWithStudent() {
        when(studentService.saveStudent(any(Student.class))).thenReturn(studentResponse);

        ResponseStructure<Student> result = studentController.saveStudent(student);

        assertNotNull(result);
        assertEquals(200, result.getStatus());
        assertEquals("Success", result.getMessage());
        assertNotNull(result.getData());
        assertEquals("John Doe", result.getData().getName());
        assertEquals(85, result.getData().getMarks());
        verify(studentService, times(1)).saveStudent(any(Student.class));
    }

    @Test
    void testSaveStudent_DelegatesCorrectStudentToService() {
        Student newStudent = new Student();
        newStudent.setName("Jane Doe");
        newStudent.setMarks(90);

        ResponseStructure<Student> newResponse = new ResponseStructure<>();
        newResponse.setStatus(201);
        newResponse.setMessage("Created");
        newResponse.setData(newStudent);

        when(studentService.saveStudent(any(Student.class))).thenReturn(newResponse);

        ResponseStructure<Student> result = studentController.saveStudent(newStudent);

        assertNotNull(result);
        assertEquals(201, result.getStatus());
        assertEquals("Created", result.getMessage());
        assertEquals("Jane Doe", result.getData().getName());
        assertEquals(90, result.getData().getMarks());
        verify(studentService, times(1)).saveStudent(newStudent);
    }

    @Test
    void testSaveStudent_WhenServiceReturnsNull_ReturnsNull() {
        when(studentService.saveStudent(any(Student.class))).thenReturn(null);

        ResponseStructure<Student> result = studentController.saveStudent(student);

        assertNull(result);
        verify(studentService, times(1)).saveStudent(any(Student.class));
    }

    @Test
    void testSaveStudent_WhenServiceThrowsException_PropagatesException() {
        when(studentService.saveStudent(any(Student.class)))
                .thenThrow(new RuntimeException("Service error"));

        assertThrows(RuntimeException.class, () -> studentController.saveStudent(student));
        verify(studentService, times(1)).saveStudent(any(Student.class));
    }

    // ===================== getStudentById Tests =====================

    @Test
    void testGetStudentById_ReturnsCorrectStudent() {
        when(studentService.getStudentById(1)).thenReturn(studentResponse);

        ResponseStructure<Student> result = studentController.getStudentById(1);

        assertNotNull(result);
        assertEquals(200, result.getStatus());
        assertEquals("Success", result.getMessage());
        assertNotNull(result.getData());
        assertEquals(1, result.getData().getId());
        assertEquals("John Doe", result.getData().getName());
        verify(studentService, times(1)).getStudentById(1);
    }

    @Test
    void testGetStudentById_WithDifferentId_CallsServiceWithCorrectId() {
        Student anotherStudent = new Student();
        anotherStudent.setId(42);
        anotherStudent.setName("Alice");
        anotherStudent.setMarks(95);

        ResponseStructure<Student> anotherResponse = new ResponseStructure<>();
        anotherResponse.setStatus(200);
        anotherResponse.setMessage("Found");
        anotherResponse.setData(anotherStudent);

        when(studentService.getStudentById(42)).thenReturn(anotherResponse);

        ResponseStructure<Student> result = studentController.getStudentById(42);

        assertNotNull(result);
        assertEquals(200, result.getStatus());
        assertEquals("Found", result.getMessage());
        assertEquals(42, result.getData().getId());
        assertEquals("Alice", result.getData().getName());
        verify(studentService, times(1)).getStudentById(42);
    }

    @Test
    void testGetStudentById_WhenStudentNotFound