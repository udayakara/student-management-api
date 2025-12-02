package com.SecondProj.youtube.LearningRestApis.service;

import com.SecondProj.youtube.LearningRestApis.dto.AddStudentRequestDto;
import com.SecondProj.youtube.LearningRestApis.dto.StudentDto;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Map;

public interface StudentService {

      List<StudentDto> getAllStudents();

     StudentDto getAllStudentsById(long id);


     StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

    void deleteStudentById(long id);

     StudentDto updateStudent(long id, AddStudentRequestDto addStudentRequestDto);

     StudentDto updatePartialStudent(long id, Map<String, Object> updates);
}
