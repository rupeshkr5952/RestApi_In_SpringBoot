package com.rupesh.LearningRESTAPI.dto;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDto {
    private Long id;
    private String name;
    private String email;
}
