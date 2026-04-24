package com.example.ExceptionHandlerscode.service;

import com.example.ExceptionHandlerscode.entity.Student;
import com.example.ExceptionHandlerscode.repository.StudentRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository repository;

    @InjectMocks
    private StudentService service;

    //  Save Student Test
    @Test
    void testSaveStudent() {
        Student student = new Student(1, "Sakthi");

        when(repository.save(student)).thenReturn(student);

        Student result = service.saveStudent(student);

        assertEquals("Sakthi", result.getName());
        verify(repository, times(1)).save(student);
    }

    //  Get By ID Test
    @Test
    void testGetStudentById() {
        Student student = new Student(1, "Sakthi");

        when(repository.findById(1)).thenReturn(Optional.of(student));

        Student result = service.getStudentById(1);

        assertEquals(1, result.getId());
        assertEquals("Sakthi", result.getName());
    }

    //  Get All Students Test
    @Test
    void testGetAllStudents() {
        List<Student> list = Arrays.asList(
                new Student(1, "A"),
                new Student(2, "B")
        );

        when(repository.findAll()).thenReturn(list);

        List<Student> result = service.getAllStudents();

        assertEquals(2, result.size());
    }

    // Delete Test
    @Test
    void testDeleteStudent() {
        doNothing().when(repository).deleteById(1);

        service.deleteStudent(1);

        verify(repository, times(1)).deleteById(1);
    }
}