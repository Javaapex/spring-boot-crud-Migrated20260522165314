package com.jsp.SpringBootCRUD;

import com.jsp.SpringBootCRUD.Dto.Student;
import com.jsp.SpringBootCRUD.Repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class StudentDaoTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentDao studentDao;

    private Student student1;
    private Student student2;

    @BeforeEach
    void setUp() {
        student1 = new Student();
        student1.setId(1);
        student1.setName("Alice");
        student1.setEmail("alice@example.com");

        student2 = new Student();
        student2.setId(2);
        student2.setName("Bob");
        student2.setEmail("bob@example.com");
    }

    // ---- saveStudent ----

    @Test
    void saveStudent_shouldReturnSavedStudent() {
        when(studentRepository.save(student1)).thenReturn(student1);

        Student result = studentDao.saveStudent(student1);

        assertNotNull(result);
        assertEquals("Alice", result.getName());
        assertEquals("alice@example.com", result.getEmail());
        verify(studentRepository, times(1)).save(student1);
    }

    @Test
    void saveStudent_shouldDelegateToRepository() {
        Student newStudent = new Student();
        newStudent.setName("Charlie");
        newStudent.setEmail("charlie@example.com");

        when(studentRepository.save(newStudent)).thenReturn(newStudent);

        Student result = studentDao.saveStudent(newStudent);

        assertEquals("Charlie", result.getName());
        assertEquals("charlie@example.com", result.getEmail());
        verify(studentRepository).save(newStudent);
    }

    @Test
    void saveStudent_withNullStudent_shouldDelegateToRepository() {
        when(studentRepository.save(null)).thenReturn(null);

        Student result = studentDao.saveStudent(null);

        assertNull(result);
        verify(studentRepository).save(null);
    }

    // ---- getStudentById ----

    @Test
    void getStudentById_whenStudentExists_shouldReturnStudent() {
        when(studentRepository.findById(1)).thenReturn(Optional.of(student1));

        Student result = studentDao.getStudentById(1);

        assertNotNull(result);
        assertEquals(1, result.getId());
        assertEquals("Alice", result.getName());
        assertEquals("alice@example.com", result.getEmail());
    }

    @Test
    void getStudentById_whenStudentDoesNotExist_shouldReturnNull() {
        when(studentRepository.findById(99)).thenReturn(Optional.empty());

        Student result = studentDao.getStudentById(99);

        assertNull(result);
    }

    @Test
    void getStudentById_withZeroId_whenNotFound_shouldReturnNull() {
        when(studentRepository.findById(0)).thenReturn(Optional.empty());

        Student result = studentDao.getStudentById(0);

        assertNull(result);
        verify(studentRepository).findById(0);
    }

    // ---- getAllStudent ----

    @Test
    void getAllStudent_shouldReturnAllStudents() {
        List<Student> students = Arrays.asList(student1, student2);
        when(studentRepository.findAll()).thenReturn(students);

        List<Student> result = studentDao.getAllStudent();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Alice", result.get(0).getName());
        assertEquals("Bob", result.get(1).getName());
    }

    @Test
    void getAllStudent_whenNoStudents_shouldReturnEmptyList() {
        when(studentRepository.findAll()).thenReturn(Collections.emptyList());

        List<Student> result = studentDao.getAllStudent();

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void getAllStudent_shouldDelegateToRepository() {
        when(studentRepository.findAll()).thenReturn(Collections.singletonList(student1));

        List<Student> result = studentDao.getAllStudent();

        assertEquals(1, result.size());
        verify(studentRepository, times(1)).findAll();
    }

    // ---- updateStudent ----

    @Test
    void updateStudent_whenStudentExists_shouldUpdateAndReturnStudent() {
        Student updatedData = new Student();
        updatedData.setName("Alice Updated");
        updatedData.setEmail("alice.updated@example.com");

        when(studentRepository.findById(1)).thenReturn(Optional.of(student1));
        when(studentRepository.save(any(Student.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Student result = studentDao.updateStudent(updatedData, 1);

        assertNotNull(result);
        assertEquals("Alice Updated", result.getName());
        assertEquals("alice.updated@example.com", result.getEmail());
        verify(studentRepository).save(any(Student.class));
    }

    @Test
    void updateStudent_whenStudentDoesNotExist_shouldReturnNull() {
        Student updatedData = new Student();
        updatedData.setName("Ghost");
        updatedData.setEmail("ghost@example.com");

        when(studentRepository.findById