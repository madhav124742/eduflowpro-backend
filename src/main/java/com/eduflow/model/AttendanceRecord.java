package com.eduflow.model;

import java.time.LocalDate;

public class AttendanceRecord {
    private String id;
    private LocalDate date;
    private boolean present;

    public AttendanceRecord() {}

    public AttendanceRecord(String id, LocalDate date, boolean present) {
        this.id = id;
        this.date = date;
        this.present = present;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public boolean isPresent() { return present; }
    public void setPresent(boolean present) { this.present = present; }
}
