package com.rupesh.LearningRESTAPI.service;
import com.rupesh.LearningRESTAPI.dto.AddStudentRequestDto;
import com.rupesh.LearningRESTAPI.dto.StudentDto;
import org.jspecify.annotations.Nullable;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Map;

public interface StudentService {
    List<StudentDto> getAllStudent();
    StudentDto getStudentId(Long id);

    StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

    void deleteStudentById(Long id);

    StudentDto updateStudentById(Long id, AddStudentRequestDto addStudentRequestDto);

    ResponseEntity<StudentDto> updatePatchStudentById(Long id, Map<String, Object> updates);
}
