package com.rupesh.LearningRESTAPI.controller;
import com.rupesh.LearningRESTAPI.dto.AddStudentRequestDto;
import com.rupesh.LearningRESTAPI.dto.StudentDto;
import com.rupesh.LearningRESTAPI.entity.Student;
import com.rupesh.LearningRESTAPI.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/students")
public class StudentController {

    public final StudentService studentService;

    @GetMapping
    public ResponseEntity<List<StudentDto>> getStudent(){
        return ResponseEntity.status(HttpStatus.OK).body(studentService.getAllStudent());
    }

    @GetMapping("/{id}")
    public StudentDto getStudentId(@PathVariable Long id){
        return studentService.getStudentId(id);
    }

    @PostMapping
    public ResponseEntity<StudentDto> createStudent(@Valid @RequestBody AddStudentRequestDto addStudentRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNewStudent(addStudentRequestDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudentById(@PathVariable Long id){
        studentService.deleteStudentById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDto> updateStudentById(@PathVariable Long id,@RequestBody AddStudentRequestDto addStudentRequestDto){

        return ResponseEntity.ok(studentService.updateStudentById(id,addStudentRequestDto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<StudentDto> updatePatchStudentById(@PathVariable Long id, @RequestBody Map<String,Object> updates){
        return studentService.updatePatchStudentById(id,updates);
    }

}
