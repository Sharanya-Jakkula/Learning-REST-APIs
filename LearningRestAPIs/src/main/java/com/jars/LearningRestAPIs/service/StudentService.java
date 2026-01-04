package com.jars.LearningRestAPIs.service;

import com.jars.LearningRestAPIs.dto.AddStudentRequestDto;
import com.jars.LearningRestAPIs.dto.StudentDto;
import com.jars.LearningRestAPIs.entity.Student;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Map;

public interface StudentService {
    List<StudentDto> getAllStudents();

    StudentDto getStudentById(Long id);

    StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

    void deleteStudentById(Long id);

     StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto);

    StudentDto updatePartialStudent(Long id, Map<String, Object> updates);
}
