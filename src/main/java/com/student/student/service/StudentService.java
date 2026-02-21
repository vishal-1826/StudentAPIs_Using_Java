package com.student.student.service;

import com.student.student.dto.StudentRequest;
import com.student.student.dto.StudentResponse;

import java.util.List;

public interface StudentService {

     StudentResponse createStudent(StudentRequest request);
     List<StudentResponse> getAllStudents();
     StudentResponse getStudentById(Long id);
     StudentResponse updateStudent(Long id,StudentRequest request);
     void  deleteStudent(Long id);
}
