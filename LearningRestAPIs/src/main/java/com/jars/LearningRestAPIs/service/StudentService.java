package com.jars.LearningRestAPIs.service;

import com.jars.LearningRestAPIs.dto.StudentDto;
import com.jars.LearningRestAPIs.entity.Student;

import java.util.List;

public interface StudentService {
    List<StudentDto> getAllStudents();

    StudentDto getStudentById(Long id);
}
