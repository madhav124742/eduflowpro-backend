package com.eduflow.model;

import java.time.LocalDate;

public class MarksRecord {
    private String id;
    private String sub1Name;
    private int subject1;
    private String sub2Name;
    private int subject2;
    private String sub3Name;
    private int subject3;
    private String sub4Name;
    private int subject4;
    private String sub5Name;
    private int subject5;
    
    private int totalMarks;
    private double percentage;
    private String grade;
    private String result; // Pass / Fail
    private LocalDate entryDate;

    public MarksRecord() {}

    public void calculateResult() {
        this.totalMarks = subject1 + subject2 + subject3 + subject4 + subject5;
        this.percentage = this.totalMarks / 5.0;
        
        if (this.percentage >= 40) {
            this.result = "Pass";
            if (this.percentage >= 90) this.grade = "A";
            else if (this.percentage >= 75) this.grade = "B";
            else if (this.percentage >= 50) this.grade = "C";
            else this.grade = "D";
        } else {
            this.result = "Fail";
            this.grade = "F";
        }
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getSub1Name() { return sub1Name; }
    public void setSub1Name(String name) { this.sub1Name = name; }
    public int getSubject1() { return subject1; }
    public void setSubject1(int subject1) { this.subject1 = subject1; }
    
    public String getSub2Name() { return sub2Name; }
    public void setSub2Name(String name) { this.sub2Name = name; }
    public int getSubject2() { return subject2; }
    public void setSubject2(int subject2) { this.subject2 = subject2; }
    
    public String getSub3Name() { return sub3Name; }
    public void setSub3Name(String name) { this.sub3Name = name; }
    public int getSubject3() { return subject3; }
    public void setSubject3(int subject3) { this.subject3 = subject3; }

    public String getSub4Name() { return sub4Name; }
    public void setSub4Name(String name) { this.sub4Name = name; }
    public int getSubject4() { return subject4; }
    public void setSubject4(int subject4) { this.subject4 = subject4; }

    public String getSub5Name() { return sub5Name; }
    public void setSub5Name(String name) { this.sub5Name = name; }
    public int getSubject5() { return subject5; }
    public void setSubject5(int subject5) { this.subject5 = subject5; }

    public int getTotalMarks() { return totalMarks; }
    public void setTotalMarks(int totalMarks) { this.totalMarks = totalMarks; }
    public double getPercentage() { return percentage; }
    public void setPercentage(double percentage) { this.percentage = percentage; }
    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }
    public String getResult() { return result; }
    public void setResult(String result) { this.result = result; }
    public LocalDate getEntryDate() { return entryDate; }
    public void setEntryDate(LocalDate entryDate) { this.entryDate = entryDate; }
}
