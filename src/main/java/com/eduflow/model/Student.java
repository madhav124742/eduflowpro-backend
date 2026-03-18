package com.eduflow.model;

import java.util.ArrayList;
import java.util.List;

public class Student {
    private String id;
    private String name;
    private String rollNumber;
    private String className;
    
    private List<AttendanceRecord> attendanceRecords = new ArrayList<>();
    private List<MarksRecord> marksRecords = new ArrayList<>();

    public Student() {}

    public Student(String id, String name, String rollNumber, String className) {
        this.id = id;
        this.name = name;
        this.rollNumber = rollNumber;
        this.className = className;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getRollNumber() { return rollNumber; }
    public void setRollNumber(String rollNumber) { this.rollNumber = rollNumber; }
    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }
    
    public List<AttendanceRecord> getAttendanceRecords() { return attendanceRecords; }
    public void setAttendanceRecords(List<AttendanceRecord> attendanceRecords) { this.attendanceRecords = attendanceRecords; }
    
    public List<MarksRecord> getMarksRecords() { return marksRecords; }
    public void setMarksRecords(List<MarksRecord> marksRecords) { this.marksRecords = marksRecords; }

    // Helper methods for Dashboard
    public double getAttendancePercentage() {
        if (attendanceRecords.isEmpty()) return 0.0;
        long presentCount = attendanceRecords.stream().filter(AttendanceRecord::isPresent).count();
        return (double) presentCount / attendanceRecords.size() * 100.0;
    }

    public MarksRecord getLatestMarks() {
        if (marksRecords.isEmpty()) return null;
        return marksRecords.get(marksRecords.size() - 1);
    }
    
    public String getPerformanceTrend() {
        if (marksRecords.size() < 2) return "Not enough data";
        MarksRecord last = marksRecords.get(marksRecords.size() - 1);
        MarksRecord previous = marksRecords.get(marksRecords.size() - 2);
        
        if (last.getPercentage() > previous.getPercentage()) return "Improving";
        else if (last.getPercentage() < previous.getPercentage()) return "Declining";
        else return "Consistent";
    }
}
