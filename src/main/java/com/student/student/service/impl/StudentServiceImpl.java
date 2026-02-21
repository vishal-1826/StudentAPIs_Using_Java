package com.student.student.service.impl;

import com.student.student.dto.StudentRequest;
import com.student.student.dto.StudentResponse;
import com.student.student.entity.Student;
import com.student.student.repository.StudentRepository;
import  com.student.student.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class StudentServiceImpl implements  StudentService {
    private final StudentRepository repository;

    public StudentServiceImpl(StudentRepository repository) {
        this.repository = repository;
    }

    @Override
    public StudentResponse createStudent(StudentRequest request) {
        Student student = new Student();
        student.setName(request.getName());
        student.setAge(request.getAge());

        Student saved = repository.save(student);

        return new StudentResponse(saved.getId(), saved.getName(), saved.getAge());
    }

    @Override
    public List<StudentResponse> getAllStudents() {
        return repository.findAll()
                .stream()
                .map(s -> new StudentResponse(s.getId(), s.getName(), s.getAge()))
                .collect(Collectors.toList());
    }

    @Override
    public StudentResponse getStudentById(Long id) {
        Student student = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        return new StudentResponse(student.getId(), student.getName(), student.getAge());
    }

    @Override
    public StudentResponse updateStudent(Long id, StudentRequest request) {
        Student student = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        student.setName(request.getName());
        student.setAge(request.getAge());

        Student updated = repository.save(student);

        return new StudentResponse(updated.getId(), updated.getName(), updated.getAge());
    }

    @Override
    public void deleteStudent(Long id) {
        repository.deleteById(id);
    }
}
