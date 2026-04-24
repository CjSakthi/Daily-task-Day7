package com.example.ExceptionHandlerscode.service;



import com.example.ExceptionHandlerscode.entity.Student;
import com.example.ExceptionHandlerscode.exception.ResourceNotFoundException;
import com.example.ExceptionHandlerscode.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    public Student getStudentById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }

    public Student saveStudent(Student student) {
        return repo.save(student);
    }

    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    public void deleteStudent(int id) {
        Student s = getStudentById(id);
        repo.delete(s);
    }
}