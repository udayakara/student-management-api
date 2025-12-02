package com.SecondProj.youtube.LearningRestApis.controller;

import com.SecondProj.youtube.LearningRestApis.dto.AddStudentRequestDto;
import com.SecondProj.youtube.LearningRestApis.dto.StudentDto;
import com.SecondProj.youtube.LearningRestApis.service.StudentService;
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

    private final StudentService studentService ;


    @GetMapping
   public ResponseEntity<List<StudentDto>> getAllStudents(){

       //return ResponseEntity.status(HttpStatus.OK).body(studentService.getAllStudents());
       return ResponseEntity.ok(studentService.getAllStudents());
   }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDto> getAllStudentsById(@PathVariable long id){

        return ResponseEntity.ok(studentService.getAllStudentsById(id));
    }

    @PostMapping
    public ResponseEntity<StudentDto> createNewStudent(@RequestBody @Valid AddStudentRequestDto addStudentRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNewStudent(addStudentRequestDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable long id){
        studentService.deleteStudentById(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<StudentDto> updateStudent(@PathVariable long id,
                                                    @RequestBody AddStudentRequestDto addStudentRequestDto){
        return ResponseEntity.ok(studentService.updateStudent(id,addStudentRequestDto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<StudentDto> updatePartialStudent(@PathVariable long id,
                                                           @RequestBody Map<String,Object> updates){
        return ResponseEntity.ok(studentService.updatePartialStudent(id,updates));
    }



}
