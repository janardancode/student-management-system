package com.springboot.student_management_system.controller;

import com.springboot.student_management_system.entity.Student;
import com.springboot.student_management_system.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/students/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    @PostMapping("/students")
    public Student saveStudent(@RequestBody Student student) {
        return studentService.saveStudent(student);
    }

    @PutMapping("/students/{id}")
    public Student updateStudent(@PathVariable Long id,
                                @RequestBody Student student) {
        return studentService.updateStudent(id, student);
    }
    @PatchMapping("/students/{id}")
    public Student patchStudent(@PathVariable Long id, @RequestBody Student student) {
        return studentService.patchStudent(id, student);
    }
    @DeleteMapping("/students/{id}")
    public String deleteStudentById(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "Student with ID " + id + " has been deleted.";
    }
}
