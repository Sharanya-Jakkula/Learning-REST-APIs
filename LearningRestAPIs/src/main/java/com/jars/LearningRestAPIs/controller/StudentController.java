package com.jars.LearningRestAPIs.controller;

import com.jars.LearningRestAPIs.dto.StudentDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    @GetMapping("/student")
    public StudentDto getStudent(){
        return new StudentDto(1L,"bunny","bunny@gmail.com");
    }

}
