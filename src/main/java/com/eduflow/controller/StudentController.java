package com.eduflow.controller;

import com.eduflow.model.AttendanceRecord;
import com.eduflow.model.MarksRecord;
import com.eduflow.model.Student;
import com.eduflow.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {

    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable String id) {
        return studentService.getStudentById(id);
    }

    @GetMapping("/search")
    public List<Student> searchStudents(@RequestParam String query) {
        return studentService.searchStudents(query);
    }

    @GetMapping("/top")
    public List<Student> getTopPerformers() {
        return studentService.getTopPerformers();
    }

    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return studentService.addStudent(student);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable String id) {
        studentService.deleteStudent(id);
    }

    @PostMapping("/{id}/attendance")
    public void addAttendance(@PathVariable String id, @RequestBody AttendanceRecord record) {
        studentService.addAttendance(id, record);
    }

    @PostMapping("/{id}/marks")
    public void addMarks(@PathVariable String id, @RequestBody MarksRecord record) {
        studentService.addMarks(id, record);
    }
}
