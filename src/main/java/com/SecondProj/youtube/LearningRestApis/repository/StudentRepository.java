package com.SecondProj.youtube.LearningRestApis.repository;

import com.SecondProj.youtube.LearningRestApis.dto.StudentDto;
import com.SecondProj.youtube.LearningRestApis.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {

}
