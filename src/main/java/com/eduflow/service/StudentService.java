package com.eduflow.service;

import com.eduflow.model.AttendanceRecord;
import com.eduflow.model.MarksRecord;
import com.eduflow.model.Student;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class StudentService {

    private final List<Student> students = new ArrayList<>();

    public StudentService() {
        // Add some dummy data
        Student s1 = new Student(UUID.randomUUID().toString(), "Alice Smith", "101", "10th Grade");
        Student s2 = new Student(UUID.randomUUID().toString(), "Bob Jones", "102", "10th Grade");
        Student s3 = new Student(UUID.randomUUID().toString(), "Charlie Brown", "103", "10th Grade");
        
        // Add random attendance
        s1.getAttendanceRecords().add(new AttendanceRecord(UUID.randomUUID().toString(), LocalDate.now().minusDays(1), true));
        s1.getAttendanceRecords().add(new AttendanceRecord(UUID.randomUUID().toString(), LocalDate.now(), true));

        // Add some marks
        MarksRecord m1 = new MarksRecord();
        m1.setId(UUID.randomUUID().toString());
        m1.setSub1Name("Math"); m1.setSubject1(85); 
        m1.setSub2Name("Science"); m1.setSubject2(90); 
        m1.setSub3Name("English"); m1.setSubject3(88); 
        m1.setSub4Name("History"); m1.setSubject4(92); 
        m1.setSub5Name("Art"); m1.setSubject5(89);
        m1.setEntryDate(LocalDate.now());
        m1.calculateResult();
        s1.getMarksRecords().add(m1);

        MarksRecord m2 = new MarksRecord();
        m2.setId(UUID.randomUUID().toString());
        m2.setSub1Name("Math"); m2.setSubject1(45); 
        m2.setSub2Name("Science"); m2.setSubject2(55); 
        m2.setSub3Name("English"); m2.setSubject3(60); 
        m2.setSub4Name("History"); m2.setSubject4(50); 
        m2.setSub5Name("Art"); m2.setSubject5(48);
        m2.setEntryDate(LocalDate.now());
        m2.calculateResult();
        s2.getMarksRecords().add(m2);

        students.add(s1);
        students.add(s2);
        students.add(s3);
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public Student getStudentById(String id) {
        return students.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Student addStudent(Student student) {
        student.setId(UUID.randomUUID().toString());
        students.add(student);
        return student;
    }

    public void deleteStudent(String id) {
        students.removeIf(s -> s.getId().equals(id));
    }

    public List<Student> searchStudents(String query) {
        if (query == null || query.trim().isEmpty()) {
            return students;
        }
        String lowerQuery = query.toLowerCase();
        return students.stream()
                .filter(s -> s.getName().toLowerCase().contains(lowerQuery) || 
                             s.getRollNumber().toLowerCase().contains(lowerQuery))
                .collect(Collectors.toList());
    }

    public void addAttendance(String studentId, AttendanceRecord record) {
        Student student = getStudentById(studentId);
        if (student != null) {
            record.setId(UUID.randomUUID().toString());
            if (record.getDate() == null) {
                record.setDate(LocalDate.now());
            }
            student.getAttendanceRecords().add(record);
        }
    }

    public void addMarks(String studentId, MarksRecord record) {
        Student student = getStudentById(studentId);
        if (student != null) {
            record.setId(UUID.randomUUID().toString());
            record.setEntryDate(LocalDate.now());
            record.calculateResult();
            student.getMarksRecords().add(record);
        }
    }

    public List<Student> getTopPerformers() {
        return students.stream()
                .filter(s -> !s.getMarksRecords().isEmpty())
                .sorted((s1, s2) -> Double.compare(
                        s2.getLatestMarks().getPercentage(),
                        s1.getLatestMarks().getPercentage()
                ))
                .limit(3)
                .collect(Collectors.toList());
    }
}
