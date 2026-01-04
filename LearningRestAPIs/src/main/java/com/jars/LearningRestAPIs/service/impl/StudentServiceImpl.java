package com.jars.LearningRestAPIs.service.impl;

import com.jars.LearningRestAPIs.dto.StudentDto;
import com.jars.LearningRestAPIs.entity.Student;
import com.jars.LearningRestAPIs.repository.StudentRepository;
import com.jars.LearningRestAPIs.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;


    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> students=studentRepository.findAll();
        return students
                .stream()
                .map(student -> new StudentDto(student.getId(),student.getName(),student.getEmail()))
                .toList();

    }

    @Override
    public StudentDto getStudentById(Long id) {
        Student student= studentRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Student not found with ID : "+id));

    }
}
