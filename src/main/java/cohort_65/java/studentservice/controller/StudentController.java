package cohort_65.java.studentservice.controller;

import cohort_65.java.studentservice.dto.NewStudentDto;
import cohort_65.java.studentservice.dto.StudentDto;
import cohort_65.java.studentservice.service.StudentServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class StudentController {

    @Autowired
    StudentServiceImpl studentService;

    @PostMapping("/student")
    public boolean addStudent(@RequestBody NewStudentDto newStudent) {
        return studentService.addStudent(newStudent);
    }

    @GetMapping("/student/{id}")
    public StudentDto findStudent(@PathVariable int id){
        return studentService.findStudent(id);
    }
}
