package com.rupesh.LearningRESTAPI.service;
import com.rupesh.LearningRESTAPI.dto.AddStudentRequestDto;
import com.rupesh.LearningRESTAPI.dto.StudentDto;
import com.rupesh.LearningRESTAPI.entity.Student;
import com.rupesh.LearningRESTAPI.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService{

    public final StudentRepository studentRepository;
    public final ModelMapper modelMapper;

    @Override
    public List<StudentDto> getAllStudent() {
        List<Student> students = studentRepository.findAll();

        List <StudentDto> studentDtoList = students
                .stream()
                .map(student -> new StudentDto(student.getId(),student.getName(),student.getEmail()))
                .toList();
        return studentDtoList;
    }

    @Override
    public StudentDto getStudentId(Long id) {
        Student student = studentRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Id not Found"));
        return modelMapper.map(student,StudentDto.class);
    }

    @Override
    public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto) {
        Student newStudent = modelMapper.map(addStudentRequestDto,Student.class);
        Student student = studentRepository.save(newStudent);
        return modelMapper.map(student,StudentDto.class);
    }

    @Override
    public void deleteStudentById(Long id) {
        if (!studentRepository.existsById(id)){
            throw new IllegalArgumentException("Student does not exits by this id: "+id);
        }
        studentRepository.deleteById(id);
    }

    @Override
    public StudentDto updateStudentById(Long id, AddStudentRequestDto addStudentRequestDto) {
        Student student = studentRepository.findById(id).orElseThrow(() ->new IllegalArgumentException("Student does not found by this id: "+id));
        modelMapper.map(addStudentRequestDto,student);
        student = studentRepository.save(student);
        return modelMapper.map(student,StudentDto.class);
    }

    @Override
    public ResponseEntity<StudentDto> updatePatchStudentById(Long id, Map<String, Object> updates) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found of this id : "+id));
        updates.forEach((field,value) ->{
                switch(field) {
                    case "name":
                        student.setName((String) value);
                        break;
                    case "email":
                        student.setEmail((String) value);
                        break;
                    default:
                        throw new IllegalArgumentException("Field is not supported");
                }
                });
        Student saveStudent = studentRepository.save(student);
        return ResponseEntity.ok(modelMapper.map(saveStudent,StudentDto.class));
    }


}
