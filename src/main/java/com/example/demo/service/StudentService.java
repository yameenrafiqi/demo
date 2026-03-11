package com.example.demo.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;

@Service
public class StudentService {

 private final StudentRepository repository;

 public StudentService(StudentRepository repository) {
  this.repository = repository;
 }

 public List<Student> getAllStudents() {
  return repository.findAll();
 }

 public void saveStudent(Student student) {

    Student existing = repository.findByEmail(student.getEmail());

    if(existing != null){
        throw new RuntimeException("Email already exists");
    }

    repository.save(student);
}
}
