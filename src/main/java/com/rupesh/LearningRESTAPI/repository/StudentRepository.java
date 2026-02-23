package com.rupesh.LearningRESTAPI.repository;

import com.rupesh.LearningRESTAPI.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Long> {
}
