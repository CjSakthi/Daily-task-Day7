package com.example.ExceptionHandlerscode.repository;

import org.springframework.data.jpa.repository.JpaRepository;



import com.example.ExceptionHandlerscode.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer> {
}